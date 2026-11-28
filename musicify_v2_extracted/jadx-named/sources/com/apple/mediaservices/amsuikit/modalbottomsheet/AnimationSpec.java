package com.apple.mediaservices.amsuikit.modalbottomsheet;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p150H.AbstractC1761M0;
import p150H.AbstractC1765O0;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1791b0;
import p150H.C1793c;
import p150H.C1821o;
import p150H.C1823p;
import p150H.InterfaceC1825q;
import p170I.C2126l0;
import p170I.C2128m;
import p170I.InterfaceC2049E;
import p295O1.C4296j;
import p295O1.C4298l;
import p355Qj.C4888s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000 \u00062\u00020\u0001:\u0004\u0007\b\t\u0006J\u0017\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "Companion", "NoAnimation", "Forward", "Back", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface AnimationSpec {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "()V", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Back implements AnimationSpec {
        public static final int $stable = 0;
        public static final Back INSTANCE = new Back();

        private Back() {
        }

        @Override // com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec
        public C1791b0 transitionSpec(InterfaceC1825q<?> interfaceC1825q) {
            C19981l.m26525g(interfaceC1825q, "<this>");
            return AnimationSpec.INSTANCE.m32675createSlide1vsKlw(interfaceC1825q, 5);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;", "", "<init>", "()V", "LH/q;", "direction", "LH/b0;", "createSlide-1v-sKlw", "(LH/q;I)LH/b0;", "createSlide", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: createSlide-1v-sKlw, reason: not valid java name */
        public final C1791b0 m32675createSlide1vsKlw(InterfaceC1825q<?> interfaceC1825q, int i10) {
            long j10 = 1;
            C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 400.0f, new C4296j((j10 & 4294967295L) | (j10 << 32)), 1);
            C1763N0 c1763n0Mo3051c = interfaceC1825q.mo3051c(i10, c2126l0M3508e, C1821o.f5884a);
            C1767P0 c1767p0Mo3050a = interfaceC1825q.mo3050a(i10, c2126l0M3508e, C1823p.f5891a);
            int i11 = C1793c.f5791b;
            return interfaceC1825q.mo3052f(new C1791b0(c1763n0Mo3051c, c1767p0Mo3050a), C1793c.m3029c(new C4888s(1), 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC2049E createSlide_1v_sKlw$lambda$0(C4298l c4298l, C4298l c4298l2) {
            return C2128m.m3507d();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "()V", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Forward implements AnimationSpec {
        public static final int $stable = 0;
        public static final Forward INSTANCE = new Forward();

        private Forward() {
        }

        @Override // com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec
        public C1791b0 transitionSpec(InterfaceC1825q<?> interfaceC1825q) {
            C19981l.m26525g(interfaceC1825q, "<this>");
            return AnimationSpec.INSTANCE.m32675createSlide1vsKlw(interfaceC1825q, 4);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "()V", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class NoAnimation implements AnimationSpec {
        public static final int $stable = 0;
        public static final NoAnimation INSTANCE = new NoAnimation();

        private NoAnimation() {
        }

        @Override // com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec
        public C1791b0 transitionSpec(InterfaceC1825q<?> interfaceC1825q) {
            C19981l.m26525g(interfaceC1825q, "<this>");
            C1763N0 c1763n0 = AbstractC1761M0.f5720a;
            C1767P0 c1767p0 = AbstractC1765O0.f5725a;
            int i10 = C1793c.f5791b;
            return interfaceC1825q.mo3052f(new C1791b0(c1763n0, c1767p0), null);
        }
    }

    C1791b0 transitionSpec(InterfaceC1825q<?> interfaceC1825q);
}
