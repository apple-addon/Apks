package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000 \u00062\u00020\u0001:\u0004\u0007\b\t\u0006J\u0017\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "Companion", "NoAnimation", "Forward", "Back", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AnimationSpec {
    public static final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "()V", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Back implements com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Back INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Back r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Back
                r0.<init>()
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Back.INSTANCE = r0
                return
        }

        private Back() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec
        public H.C1154b0 transitionSpec(H.InterfaceC1183q<?> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Companion r1 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion
                r0 = 5
                H.b0 r1 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion.m369access$createSlide1vsKlw(r1, r2, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;", "", "<init>", "()V", "LH/q;", "direction", "LH/b0;", "createSlide-1v-sKlw", "(LH/q;I)LH/b0;", "createSlide", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion $$INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Companion r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Companion
                r0.<init>()
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ I.E a(O1.l r0, O1.l r1) {
                I.E r0 = createSlide_1v_sKlw$lambda$0(r0, r1)
                return r0
        }

        /* JADX INFO: renamed from: access$createSlide-1v-sKlw, reason: not valid java name */
        public static final /* synthetic */ H.C1154b0 m369access$createSlide1vsKlw(com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion r0, H.InterfaceC1183q r1, int r2) {
                H.b0 r0 = r0.m370createSlide1vsKlw(r1, r2)
                return r0
        }

        /* JADX INFO: renamed from: createSlide-1v-sKlw, reason: not valid java name */
        private final H.C1154b0 m370createSlide1vsKlw(H.InterfaceC1183q<?> r7, int r8) {
                r6 = this;
                r6 = 1
                long r0 = (long) r6
                r2 = 32
                long r2 = r0 << r2
                r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r4
                long r0 = r0 | r2
                O1.j r2 = new O1.j
                r2.<init>(r0)
                r0 = 0
                r1 = 1137180672(0x43c80000, float:400.0)
                I.l0 r0 = I.C1251m.e(r0, r1, r2, r6)
                H.o r1 = H.C1179o.f5838a
                H.N0 r1 = r7.c(r8, r0, r1)
                H.p r2 = H.C1181p.f5845a
                H.P0 r8 = r7.a(r8, r0, r2)
                int r0 = H.C1155c.f5745b
                H.b0 r0 = new H.b0
                r0.<init>(r1, r8)
                Qj.s r8 = new Qj.s
                r8.<init>(r6)
                H.b1 r6 = H.C1155c.c(r8, r6)
                H.b0 r6 = r7.f(r0, r6)
                return r6
        }

        private static final I.E createSlide_1v_sKlw$lambda$0(O1.l r0, O1.l r1) {
                I.j0 r0 = I.C1251m.d()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "()V", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Forward implements com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Forward INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Forward r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Forward
                r0.<init>()
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Forward.INSTANCE = r0
                return
        }

        private Forward() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec
        public H.C1154b0 transitionSpec(H.InterfaceC1183q<?> r2) {
                r1 = this;
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Companion r1 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion
                r0 = 4
                H.b0 r1 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion.m369access$createSlide1vsKlw(r1, r2, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "()V", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NoAnimation implements com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec {
        public static final int $stable = 0;
        public static final com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.NoAnimation INSTANCE = null;

        static {
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$NoAnimation r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$NoAnimation
                r0.<init>()
                com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.NoAnimation.INSTANCE = r0
                return
        }

        private NoAnimation() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec
        public H.C1154b0 transitionSpec(H.InterfaceC1183q<?> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                kotlin.jvm.internal.l.g(r3, r2)
                H.N0 r2 = H.M0.f5674a
                H.P0 r0 = H.O0.f5679a
                int r1 = H.C1155c.f5745b
                H.b0 r1 = new H.b0
                r1.<init>(r2, r0)
                r2 = 0
                H.b0 r2 = r3.f(r1, r2)
                return r2
        }
    }

    static {
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec$Companion r0 = com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion.$$INSTANCE
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec.Companion = r0
            return
    }

    H.C1154b0 transitionSpec(H.InterfaceC1183q<?> r1);
}
