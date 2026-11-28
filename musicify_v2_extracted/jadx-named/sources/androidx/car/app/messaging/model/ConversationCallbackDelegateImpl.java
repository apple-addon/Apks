package androidx.car.app.messaging.model;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.InterfaceC8791r;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;
import p000A.C0005f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class ConversationCallbackDelegateImpl implements InterfaceC8707b {
    private final IConversationCallback mConversationCallbackBinder;

    /* JADX INFO: compiled from: MusicApp */
    public static class ConversationCallbackStub extends IConversationCallback.Stub {
        private final InterfaceC8706a mConversationCallback;

        public ConversationCallbackStub(InterfaceC8706a interfaceC8706a) {
            this.mConversationCallback = interfaceC8706a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onMarkAsRead$0() throws C0005f {
            this.mConversationCallback.getClass();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onTextReply$1(String str) throws C0005f {
            this.mConversationCallback.getClass();
            return null;
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onMarkAsRead(IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onMarkAsRead", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.messaging.model.d
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30328a.lambda$onMarkAsRead$0();
                }
            });
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onTextReply(IOnDoneCallback iOnDoneCallback, final String str) {
            RemoteUtils.m11427b(iOnDoneCallback, "onReply", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.messaging.model.c
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30326a.lambda$onTextReply$1(str);
                }
            });
        }
    }

    public ConversationCallbackDelegateImpl(InterfaceC8706a interfaceC8706a) {
        this.mConversationCallbackBinder = new ConversationCallbackStub(interfaceC8706a);
    }

    public void sendMarkAsRead(InterfaceC8791r interfaceC8791r) {
        try {
            IConversationCallback iConversationCallback = this.mConversationCallbackBinder;
            Objects.requireNonNull(iConversationCallback);
            iConversationCallback.onMarkAsRead(RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void sendTextReply(String str, InterfaceC8791r interfaceC8791r) {
        try {
            IConversationCallback iConversationCallback = this.mConversationCallbackBinder;
            Objects.requireNonNull(iConversationCallback);
            iConversationCallback.onTextReply(RemoteUtils.m11426a(), str);
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private ConversationCallbackDelegateImpl() {
        this.mConversationCallbackBinder = null;
    }
}
