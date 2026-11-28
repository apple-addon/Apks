package androidx.car.app.messaging.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ConversationItem implements androidx.car.app.model.i {
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.messaging.model.b mConversationCallbackDelegate;
    private final androidx.car.app.model.CarIcon mIcon;
    private final java.lang.String mId;
    private final boolean mIsGroupConversation;
    private final java.util.List<androidx.car.app.messaging.model.CarMessage> mMessages;
    private final p215k2.t mSelf;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.car.app.messaging.model.a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f29881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.car.app.model.CarText f29882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p215k2.t f29883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.car.app.model.CarIcon f29884d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f29885e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.util.List<androidx.car.app.messaging.model.CarMessage> f29886f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final androidx.car.app.messaging.model.b f29887g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.util.ArrayList f29888h;

        public b(androidx.car.app.messaging.model.ConversationItem r2) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = r2.getId()
                r1.f29881a = r0
                androidx.car.app.model.CarText r0 = r2.getTitle()
                r1.f29882b = r0
                k2.t r0 = r2.getSelf()
                r1.f29883c = r0
                androidx.car.app.model.CarIcon r0 = r2.getIcon()
                r1.f29884d = r0
                boolean r0 = r2.isGroupConversation()
                r1.f29885e = r0
                androidx.car.app.messaging.model.b r0 = r2.getConversationCallbackDelegate()
                r1.f29887g = r0
                java.util.List r0 = r2.getMessages()
                r1.f29886f = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List r2 = r2.getActions()
                r0.<init>(r2)
                r1.f29888h = r0
                return
        }
    }

    private ConversationItem() {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = ""
            r3.mId = r0
            androidx.car.app.model.CarText$Builder r1 = new androidx.car.app.model.CarText$Builder
            r1.<init>(r0)
            androidx.car.app.model.CarText r1 = r1.build()
            r3.mTitle = r1
            k2.t r1 = new k2.t
            r1.<init>()
            r1.f61830a = r0
            r0 = 0
            r1.f61831b = r0
            r1.f61832c = r0
            r1.f61833d = r0
            r2 = 0
            r1.f61834e = r2
            r1.f61835f = r2
            r3.mSelf = r1
            r3.mIcon = r0
            r3.mIsGroupConversation = r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.mMessages = r0
            androidx.car.app.messaging.model.ConversationCallbackDelegateImpl r0 = new androidx.car.app.messaging.model.ConversationCallbackDelegateImpl
            androidx.car.app.messaging.model.ConversationItem$a r1 = new androidx.car.app.messaging.model.ConversationItem$a
            r1.<init>()
            r0.<init>(r1)
            r3.mConversationCallbackDelegate = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r3.mActions = r0
            return
    }

    public ConversationItem(androidx.car.app.messaging.model.ConversationItem.b r3) {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = r3.f29881a
            java.util.Objects.requireNonNull(r0)
            r2.mId = r0
            androidx.car.app.model.CarText r0 = r3.f29882b
            java.util.Objects.requireNonNull(r0)
            r2.mTitle = r0
            k2.t r0 = r3.f29883c
            k2.t r0 = validateSender(r0)
            r2.mSelf = r0
            androidx.car.app.model.CarIcon r0 = r3.f29884d
            r2.mIcon = r0
            boolean r0 = r3.f29885e
            r2.mIsGroupConversation = r0
            java.util.List<androidx.car.app.messaging.model.CarMessage> r0 = r3.f29886f
            java.util.List r0 = Bi.e.l(r0)
            java.util.Objects.requireNonNull(r0)
            java.util.List r0 = (java.util.List) r0
            r2.mMessages = r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            java.lang.String r1 = "Message list cannot be empty."
            p133g1.c.g(r1, r0)
            androidx.car.app.messaging.model.b r0 = r3.f29887g
            java.util.Objects.requireNonNull(r0)
            r2.mConversationCallbackDelegate = r0
            java.util.ArrayList r3 = r3.f29888h
            java.util.List r3 = Bi.e.l(r3)
            r2.mActions = r3
            return
    }

    public static p215k2.t validateSender(p215k2.t r1) {
            java.util.Objects.requireNonNull(r1)
            java.lang.CharSequence r0 = r1.f61830a
            java.util.Objects.requireNonNull(r0)
            java.lang.String r0 = r1.f61833d
            java.util.Objects.requireNonNull(r0)
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.messaging.model.ConversationItem
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.messaging.model.ConversationItem r5 = (androidx.car.app.messaging.model.ConversationItem) r5
            java.lang.String r1 = r4.mId
            java.lang.String r3 = r5.mId
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L53
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L53
            androidx.car.app.model.CarIcon r1 = r4.mIcon
            androidx.car.app.model.CarIcon r3 = r5.mIcon
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L53
            k2.t r1 = r4.getSelf()
            k2.t r3 = r5.getSelf()
            boolean r1 = com.apple.android.music.library3.librarypin.p.d(r1, r3)
            if (r1 == 0) goto L53
            boolean r1 = r4.mIsGroupConversation
            boolean r3 = r5.mIsGroupConversation
            if (r1 != r3) goto L53
            java.util.List<androidx.car.app.messaging.model.CarMessage> r1 = r4.mMessages
            java.util.List<androidx.car.app.messaging.model.CarMessage> r3 = r5.mMessages
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L53
            java.util.List<androidx.car.app.model.Action> r4 = r4.mActions
            java.util.List<androidx.car.app.model.Action> r5 = r5.mActions
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L53
            return r0
        L53:
            return r2
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mActions
            return r0
    }

    public androidx.car.app.messaging.model.b getConversationCallbackDelegate() {
            r0 = this;
            androidx.car.app.messaging.model.b r0 = r0.mConversationCallbackDelegate
            return r0
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            return r0
    }

    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.mId
            return r0
    }

    public java.util.List<androidx.car.app.messaging.model.CarMessage> getMessages() {
            r0 = this;
            java.util.List<androidx.car.app.messaging.model.CarMessage> r0 = r0.mMessages
            return r0
    }

    public p215k2.t getSelf() {
            r0 = this;
            k2.t r0 = r0.mSelf
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r8 = this;
            k2.t r0 = r8.getSelf()
            int r0 = com.apple.android.music.library3.librarypin.p.h(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = r8.mId
            androidx.car.app.model.CarText r3 = r8.mTitle
            androidx.car.app.model.CarIcon r4 = r8.mIcon
            boolean r0 = r8.mIsGroupConversation
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            java.util.List<androidx.car.app.messaging.model.CarMessage> r6 = r8.mMessages
            java.util.List<androidx.car.app.model.Action> r7 = r8.mActions
            java.lang.Object[] r8 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7}
            int r8 = java.util.Objects.hash(r8)
            return r8
    }

    public boolean isGroupConversation() {
            r0 = this;
            boolean r0 = r0.mIsGroupConversation
            return r0
    }
}
