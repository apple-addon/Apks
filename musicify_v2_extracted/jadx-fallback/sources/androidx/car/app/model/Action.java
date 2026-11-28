package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Action {
    public static final androidx.car.app.model.Action APP_ICON = null;
    public static final androidx.car.app.model.Action BACK = null;
    public static final androidx.car.app.model.Action COMPOSE_MESSAGE = null;
    public static final int FLAG_DEFAULT = 4;
    public static final int FLAG_IS_PERSISTENT = 2;
    public static final int FLAG_PRIMARY = 1;
    public static final androidx.car.app.model.Action PAN = null;
    public static final int TYPE_APP_ICON = 65538;
    public static final int TYPE_BACK = 65539;
    public static final int TYPE_COMPOSE_MESSAGE = 65541;
    public static final int TYPE_CUSTOM = 1;
    public static final int TYPE_PAN = 65540;
    static final int TYPE_STANDARD = 65536;
    private final androidx.car.app.model.CarColor mBackgroundColor;
    private final int mFlags;
    private final androidx.car.app.model.CarIcon mIcon;
    private final boolean mIsEnabled;
    private final androidx.car.app.model.l mOnClickDelegate;
    private final androidx.car.app.model.CarText mTitle;
    private final int mType;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            androidx.car.app.model.Action r0 = new androidx.car.app.model.Action
            r1 = 65538(0x10002, float:9.1838E-41)
            r0.<init>(r1)
            androidx.car.app.model.Action.APP_ICON = r0
            androidx.car.app.model.Action r0 = new androidx.car.app.model.Action
            r1 = 65541(0x10005, float:9.1843E-41)
            r0.<init>(r1)
            androidx.car.app.model.Action.COMPOSE_MESSAGE = r0
            androidx.car.app.model.Action r0 = new androidx.car.app.model.Action
            r1 = 65539(0x10003, float:9.184E-41)
            r0.<init>(r1)
            androidx.car.app.model.Action.BACK = r0
            androidx.car.app.model.Action r0 = new androidx.car.app.model.Action
            r1 = 65540(0x10004, float:9.1841E-41)
            r0.<init>(r1)
            androidx.car.app.model.Action.PAN = r0
            return
    }

    private Action() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mTitle = r0
            r2.mIcon = r0
            androidx.car.app.model.CarColor r1 = androidx.car.app.model.CarColor.DEFAULT
            r2.mBackgroundColor = r1
            r2.mOnClickDelegate = r0
            r0 = 1
            r2.mType = r0
            r1 = 0
            r2.mFlags = r1
            r2.mIsEnabled = r0
            return
    }

    private Action(int r4) {
            r3 = this;
            r3.<init>()
            r0 = 1
            if (r4 == r0) goto L19
            r1 = 0
            r3.mTitle = r1
            r3.mIcon = r1
            androidx.car.app.model.CarColor r2 = androidx.car.app.model.CarColor.DEFAULT
            r3.mBackgroundColor = r2
            r3.mOnClickDelegate = r1
            r3.mType = r4
            r4 = 0
            r3.mFlags = r4
            r3.mIsEnabled = r0
            return
        L19:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Standard action constructor used with non standard type"
            r3.<init>(r4)
            throw r3
    }

    public Action(androidx.car.app.model.Action.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public static boolean isStandardActionType(int r1) {
            r0 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public static java.lang.String typeToString(int r1) {
            r0 = 1
            if (r1 == r0) goto L15
            switch(r1) {
                case 65538: goto L12;
                case 65539: goto Lf;
                case 65540: goto Lc;
                case 65541: goto L9;
                default: goto L6;
            }
        L6:
            java.lang.String r1 = "<unknown>"
            return r1
        L9:
            java.lang.String r1 = "COMPOSE_MESSAGE"
            return r1
        Lc:
            java.lang.String r1 = "PAN"
            return r1
        Lf:
            java.lang.String r1 = "BACK"
            return r1
        L12:
            java.lang.String r1 = "APP_ICON"
            return r1
        L15:
            java.lang.String r1 = "CUSTOM"
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.Action
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Action r5 = (androidx.car.app.model.Action) r5
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L5b
            int r1 = r4.mType
            int r3 = r5.mType
            if (r1 != r3) goto L5b
            androidx.car.app.model.CarIcon r1 = r4.mIcon
            androidx.car.app.model.CarIcon r3 = r5.mIcon
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L5b
            androidx.car.app.model.l r1 = r4.mOnClickDelegate
            if (r1 != 0) goto L2c
            r1 = r0
            goto L2d
        L2c:
            r1 = r2
        L2d:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.car.app.model.l r3 = r5.mOnClickDelegate
            if (r3 != 0) goto L37
            r3 = r0
            goto L38
        L37:
            r3 = r2
        L38:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L5b
            int r1 = r4.mFlags
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r3 = r5.mFlags
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L5b
            boolean r4 = r4.mIsEnabled
            boolean r5 = r5.mIsEnabled
            if (r4 != r5) goto L5b
            return r0
        L5b:
            return r2
    }

    public androidx.car.app.model.CarColor getBackgroundColor() {
            r0 = this;
            androidx.car.app.model.CarColor r0 = r0.mBackgroundColor
            return r0
    }

    public int getFlags() {
            r0 = this;
            int r0 = r0.mFlags
            return r0
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            return r0
    }

    public androidx.car.app.model.l getOnClickDelegate() {
            r0 = this;
            androidx.car.app.model.l r0 = r0.mOnClickDelegate
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int getType() {
            r0 = this;
            int r0 = r0.mType
            return r0
    }

    public int hashCode() {
            r6 = this;
            androidx.car.app.model.CarText r0 = r6.mTitle
            int r1 = r6.mType
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            androidx.car.app.model.l r2 = r6.mOnClickDelegate
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L10
            r2 = r4
            goto L11
        L10:
            r2 = r3
        L11:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            androidx.car.app.model.CarIcon r5 = r6.mIcon
            if (r5 != 0) goto L1a
            r3 = r4
        L1a:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r6 = r6.mIsEnabled
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r6}
            int r6 = java.util.Objects.hash(r6)
            return r6
    }

    public boolean isEnabled() {
            r0 = this;
            boolean r0 = r0.mIsEnabled
            return r0
    }

    public boolean isStandard() {
            r0 = this;
            int r0 = r0.mType
            boolean r0 = isStandardActionType(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[type: "
            r0.<init>(r1)
            int r1 = r2.mType
            java.lang.String r1 = typeToString(r1)
            r0.append(r1)
            java.lang.String r1 = ", icon: "
            r0.append(r1)
            androidx.car.app.model.CarIcon r1 = r2.mIcon
            r0.append(r1)
            java.lang.String r1 = ", bkg: "
            r0.append(r1)
            androidx.car.app.model.CarColor r1 = r2.mBackgroundColor
            r0.append(r1)
            java.lang.String r1 = ", isEnabled: "
            r0.append(r1)
            boolean r2 = r2.mIsEnabled
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
