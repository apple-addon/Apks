package androidx.car.app.messaging.model;

import A.f;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.r;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class ConversationCallbackDelegateImpl implements b {
    private final IConversationCallback mConversationCallbackBinder;

    /* JADX INFO: compiled from: MusicApp */
    public static class ConversationCallbackStub extends IConversationCallback.Stub {
        private final a mConversationCallback;

        public ConversationCallbackStub(a aVar) {
            this.mConversationCallback = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onMarkAsRead$0() throws f {
            this.mConversationCallback.getClass();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onTextReply$1(String str) throws f {
            this.mConversationCallback.getClass();
            return null;
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onMarkAsRead(IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onMarkAsRead", new RemoteUtils.a() { // from class: androidx.car.app.messaging.model.d
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29891a.lambda$onMarkAsRead$0();
                }
            });
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onTextReply(IOnDoneCallback iOnDoneCallback, final String str) {
            RemoteUtils.b(iOnDoneCallback, "onReply", new RemoteUtils.a() { // from class: androidx.car.app.messaging.model.c
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29889a.lambda$onTextReply$1(str);
                }
            });
        }
    }

    public ConversationCallbackDelegateImpl(a aVar) {
        this.mConversationCallbackBinder = new ConversationCallbackStub(aVar);
    }

    public void sendMarkAsRead(r rVar) {
        try {
            IConversationCallback iConversationCallback = this.mConversationCallbackBinder;
            Objects.requireNonNull(iConversationCallback);
            iConversationCallback.onMarkAsRead(RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void sendTextReply(String str, r rVar) {
        try {
            IConversationCallback iConversationCallback = this.mConversationCallbackBinder;
            Objects.requireNonNull(iConversationCallback);
            iConversationCallback.onTextReply(RemoteUtils.a(), str);
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private ConversationCallbackDelegateImpl() {
        this.mConversationCallbackBinder = null;
    }
}
