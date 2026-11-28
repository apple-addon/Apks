package com.google.android.exoplayer2.util;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EventDispatcher<T> {
    private final CopyOnWriteArrayList<HandlerAndListener<T>> listeners = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: MusicApp */
    public interface Event<T> {
        void sendTo(T t9);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class HandlerAndListener<T> {
        private final Handler handler;
        private final T listener;
        private boolean released;

        public HandlerAndListener(Handler handler, T t9) {
            this.handler = handler;
            this.listener = t9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$dispatch$0(Event event) {
            if (this.released) {
                return;
            }
            event.sendTo(this.listener);
        }

        public void dispatch(final Event<T> event) {
            this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54020a.lambda$dispatch$0(event);
                }
            });
        }

        public void release() {
            this.released = true;
        }
    }

    public void addListener(Handler handler, T t9) {
        Assertions.checkArgument((handler == null || t9 == null) ? false : true);
        removeListener(t9);
        this.listeners.add(new HandlerAndListener<>(handler, t9));
    }

    public void dispatch(Event<T> event) {
        Iterator<HandlerAndListener<T>> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().dispatch(event);
        }
    }

    public void removeListener(T t9) {
        for (HandlerAndListener<T> handlerAndListener : this.listeners) {
            if (((HandlerAndListener) handlerAndListener).listener == t9) {
                handlerAndListener.release();
                this.listeners.remove(handlerAndListener);
            }
        }
    }
}
