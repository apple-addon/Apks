package com.apple.mediaservices.amsuikit.modalbottomsheet;

import H.C1154b0;
import H.C1155c;
import H.C1179o;
import H.C1181p;
import H.InterfaceC1183q;
import H.M0;
import H.N0;
import H.O0;
import H.P0;
import I.C1250l0;
import I.C1251m;
import I.E;
import Qj.C1843s;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000 \u00062\u00020\u0001:\u0004\u0007\b\t\u0006J\u0017\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "Companion", "NoAnimation", "Forward", "Back", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AnimationSpec {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Back;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "()V", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Back implements AnimationSpec {
        public static final int $stable = 0;
        public static final Back INSTANCE = new Back();

        private Back() {
        }

        @Override // com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec
        public C1154b0 transitionSpec(InterfaceC1183q<?> interfaceC1183q) {
            kotlin.jvm.internal.l.g(interfaceC1183q, "<this>");
            return AnimationSpec.INSTANCE.m370createSlide1vsKlw(interfaceC1183q, 5);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Companion;", "", "<init>", "()V", "LH/q;", "direction", "LH/b0;", "createSlide-1v-sKlw", "(LH/q;I)LH/b0;", "createSlide", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: createSlide-1v-sKlw, reason: not valid java name */
        public final C1154b0 m370createSlide1vsKlw(InterfaceC1183q<?> interfaceC1183q, int i10) {
            long j10 = 1;
            C1250l0 c1250l0E = C1251m.e(0.0f, 400.0f, new O1.j((j10 & 4294967295L) | (j10 << 32)), 1);
            N0 n0C = interfaceC1183q.c(i10, c1250l0E, C1179o.f5838a);
            P0 p0A = interfaceC1183q.a(i10, c1250l0E, C1181p.f5845a);
            int i11 = C1155c.f5745b;
            return interfaceC1183q.f(new C1154b0(n0C, p0A), C1155c.c(new C1843s(1), 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final E createSlide_1v_sKlw$lambda$0(O1.l lVar, O1.l lVar2) {
            return C1251m.d();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$Forward;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "()V", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Forward implements AnimationSpec {
        public static final int $stable = 0;
        public static final Forward INSTANCE = new Forward();

        private Forward() {
        }

        @Override // com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec
        public C1154b0 transitionSpec(InterfaceC1183q<?> interfaceC1183q) {
            kotlin.jvm.internal.l.g(interfaceC1183q, "<this>");
            return AnimationSpec.INSTANCE.m370createSlide1vsKlw(interfaceC1183q, 4);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec$NoAnimation;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "<init>", "()V", "LH/q;", "LH/b0;", "transitionSpec", "(LH/q;)LH/b0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NoAnimation implements AnimationSpec {
        public static final int $stable = 0;
        public static final NoAnimation INSTANCE = new NoAnimation();

        private NoAnimation() {
        }

        @Override // com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec
        public C1154b0 transitionSpec(InterfaceC1183q<?> interfaceC1183q) {
            kotlin.jvm.internal.l.g(interfaceC1183q, "<this>");
            N0 n10 = M0.f5674a;
            P0 p8 = O0.f5679a;
            int i10 = C1155c.f5745b;
            return interfaceC1183q.f(new C1154b0(n10, p8), null);
        }
    }

    C1154b0 transitionSpec(InterfaceC1183q<?> interfaceC1183q);
}
