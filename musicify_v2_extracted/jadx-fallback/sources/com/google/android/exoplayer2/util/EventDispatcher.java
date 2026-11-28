package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EventDispatcher<T> {
    private final java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.util.EventDispatcher.HandlerAndListener<T>> listeners;

    /* JADX INFO: compiled from: MusicApp */
    public interface Event<T> {
        void sendTo(T r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class HandlerAndListener<T> {
        private final android.os.Handler handler;
        private final T listener;
        private boolean released;

        public HandlerAndListener(android.os.Handler r1, T r2) {
                r0 = this;
                r0.<init>()
                r0.handler = r1
                r0.listener = r2
                return
        }

        public static /* synthetic */ void a(com.google.android.exoplayer2.util.EventDispatcher.HandlerAndListener r0, com.google.android.exoplayer2.util.EventDispatcher.Event r1) {
                r0.lambda$dispatch$0(r1)
                return
        }

        public static /* synthetic */ java.lang.Object access$000(com.google.android.exoplayer2.util.EventDispatcher.HandlerAndListener r0) {
                T r0 = r0.listener
                return r0
        }

        private /* synthetic */ void lambda$dispatch$0(com.google.android.exoplayer2.util.EventDispatcher.Event r2) {
                r1 = this;
                boolean r0 = r1.released
                if (r0 != 0) goto L9
                T r1 = r1.listener
                r2.sendTo(r1)
            L9:
                return
        }

        public void dispatch(com.google.android.exoplayer2.util.EventDispatcher.Event<T> r3) {
                r2 = this;
                android.os.Handler r0 = r2.handler
                com.google.android.exoplayer2.util.a r1 = new com.google.android.exoplayer2.util.a
                r1.<init>(r2, r3)
                r0.post(r1)
                return
        }

        public void release() {
                r1 = this;
                r0 = 1
                r1.released = r0
                return
        }
    }

    public EventDispatcher() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.listeners = r0
            return
    }

    public void addListener(android.os.Handler r2, T r3) {
            r1 = this;
            if (r2 == 0) goto L6
            if (r3 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r1.removeListener(r3)
            java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.util.EventDispatcher$HandlerAndListener<T>> r1 = r1.listeners
            com.google.android.exoplayer2.util.EventDispatcher$HandlerAndListener r0 = new com.google.android.exoplayer2.util.EventDispatcher$HandlerAndListener
            r0.<init>(r2, r3)
            r1.add(r0)
            return
    }

    public void dispatch(com.google.android.exoplayer2.util.EventDispatcher.Event<T> r2) {
            r1 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.util.EventDispatcher$HandlerAndListener<T>> r1 = r1.listeners
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            com.google.android.exoplayer2.util.EventDispatcher$HandlerAndListener r0 = (com.google.android.exoplayer2.util.EventDispatcher.HandlerAndListener) r0
            r0.dispatch(r2)
            goto L6
        L16:
            return
    }

    public void removeListener(T r4) {
            r3 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.util.EventDispatcher$HandlerAndListener<T>> r0 = r3.listeners
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.util.EventDispatcher$HandlerAndListener r1 = (com.google.android.exoplayer2.util.EventDispatcher.HandlerAndListener) r1
            java.lang.Object r2 = com.google.android.exoplayer2.util.EventDispatcher.HandlerAndListener.access$000(r1)
            if (r2 != r4) goto L6
            r1.release()
            java.util.concurrent.CopyOnWriteArrayList<com.google.android.exoplayer2.util.EventDispatcher$HandlerAndListener<T>> r2 = r3.listeners
            r2.remove(r1)
            goto L6
        L21:
            return
    }
}
