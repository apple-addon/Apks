package androidx.car.app.messaging.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class ConversationCallbackDelegateImpl implements androidx.car.app.messaging.model.b {
    private final androidx.car.app.messaging.model.IConversationCallback mConversationCallbackBinder;

    /* JADX INFO: compiled from: MusicApp */
    public static class ConversationCallbackStub extends androidx.car.app.messaging.model.IConversationCallback.Stub {
        private final androidx.car.app.messaging.model.a mConversationCallback;

        public ConversationCallbackStub(androidx.car.app.messaging.model.a r1) {
                r0 = this;
                r0.<init>()
                r0.mConversationCallback = r1
                return
        }

        public static /* synthetic */ java.lang.Object A(androidx.car.app.messaging.model.ConversationCallbackDelegateImpl.ConversationCallbackStub r0, java.lang.String r1) {
                java.lang.Object r0 = r0.lambda$onTextReply$1(r1)
                return r0
        }

        private /* synthetic */ java.lang.Object lambda$onMarkAsRead$0() throws A.f {
                r0 = this;
                androidx.car.app.messaging.model.a r0 = r0.mConversationCallback
                r0.getClass()
                r0 = 0
                return r0
        }

        private /* synthetic */ java.lang.Object lambda$onTextReply$1(java.lang.String r1) throws A.f {
                r0 = this;
                androidx.car.app.messaging.model.a r0 = r0.mConversationCallback
                r0.getClass()
                r0 = 0
                return r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.messaging.model.ConversationCallbackDelegateImpl.ConversationCallbackStub r0) {
                java.lang.Object r0 = r0.lambda$onMarkAsRead$0()
                return r0
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onMarkAsRead(androidx.car.app.IOnDoneCallback r2) {
                r1 = this;
                androidx.car.app.messaging.model.d r0 = new androidx.car.app.messaging.model.d
                r0.<init>(r1)
                java.lang.String r1 = "onMarkAsRead"
                androidx.car.app.utils.RemoteUtils.b(r2, r1, r0)
                return
        }

        @Override // androidx.car.app.messaging.model.IConversationCallback
        public void onTextReply(androidx.car.app.IOnDoneCallback r2, java.lang.String r3) {
                r1 = this;
                androidx.car.app.messaging.model.c r0 = new androidx.car.app.messaging.model.c
                r0.<init>(r1, r3)
                java.lang.String r1 = "onReply"
                androidx.car.app.utils.RemoteUtils.b(r2, r1, r0)
                return
        }
    }

    private ConversationCallbackDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mConversationCallbackBinder = r0
            return
    }

    public ConversationCallbackDelegateImpl(androidx.car.app.messaging.model.a r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.messaging.model.ConversationCallbackDelegateImpl$ConversationCallbackStub r0 = new androidx.car.app.messaging.model.ConversationCallbackDelegateImpl$ConversationCallbackStub
            r0.<init>(r2)
            r1.mConversationCallbackBinder = r0
            return
    }

    public void sendMarkAsRead(androidx.car.app.r r1) {
            r0 = this;
            androidx.car.app.messaging.model.IConversationCallback r0 = r0.mConversationCallbackBinder     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r1 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onMarkAsRead(r1)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    public void sendTextReply(java.lang.String r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.messaging.model.IConversationCallback r0 = r0.mConversationCallbackBinder     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onTextReply(r2, r1)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
