package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import p000A.C0001b;
import p010Aa.C0102h;
import p032Ba.C0283F;
import p292Nj.InterfaceC4052G;
import p361R4.C5012i;
import p389Sb.C6081k0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p828q7.EnumC21868l;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10950Y0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40237a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4052G f40238b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40239c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40240d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40241e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0 f40242f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC25617r0 f40243g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC25623t0<EnumC21868l> f40244h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40245j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40246k;

    public C10950Y0(PlaylistEditFragment playlistEditFragment, InterfaceC4052G interfaceC4052G, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, InterfaceC25623t0 interfaceC25623t3, InterfaceC25617r0 interfaceC25617r0, InterfaceC25623t0 interfaceC25623t4, InterfaceC25623t0 interfaceC25623t5, InterfaceC25623t0 interfaceC25623t6) {
        this.f40237a = playlistEditFragment;
        this.f40238b = interfaceC4052G;
        this.f40239c = interfaceC25623t0;
        this.f40240d = interfaceC25623t1;
        this.f40241e = interfaceC25623t2;
        this.f40242f = interfaceC25623t3;
        this.f40243g = interfaceC25617r0;
        this.f40244h = interfaceC25623t4;
        this.f40245j = interfaceC25623t5;
        this.f40246k = interfaceC25623t6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f40239c;
            boolean zBooleanValue = interfaceC25623t0.getValue().booleanValue();
            boolean zBooleanValue2 = this.f40240d.getValue().booleanValue();
            boolean zBooleanValue3 = this.f40241e.getValue().booleanValue();
            int iIntValue = ((Number) this.f40242f.getValue()).intValue();
            interfaceC25604n2.mo31810P(2105726404);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C10947X0(interfaceC25623t0, 0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            Object objM3c = C0001b.m3c(interfaceC25604n2, 2105761787);
            if (objM3c == c26305a) {
                objM3c = new C6081k0(this.f40243g, 3);
                interfaceC25604n2.mo31830t(objM3c);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objM3c;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(2105729907);
            PlaylistEditFragment playlistEditFragment = this.f40237a;
            boolean zMo31797C = interfaceC25604n2.mo31797C(playlistEditFragment);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0102h(playlistEditFragment, 5, this.f40244h);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21233l interfaceC21233l3 = (InterfaceC21233l) objMo31795A2;
            Object objM3c2 = C0001b.m3c(interfaceC25604n2, 2105784980);
            if (objM3c2 == c26305a) {
                objM3c2 = new C5012i(this.f40245j, 5);
                interfaceC25604n2.mo31830t(objM3c2);
            }
            InterfaceC21233l interfaceC21233l4 = (InterfaceC21233l) objM3c2;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(2105770927);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(playlistEditFragment);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C0283F(playlistEditFragment, 5, this.f40246k);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4052G interfaceC4052G = this.f40238b;
            this.f40237a.m15524w1(zBooleanValue, interfaceC21233l, interfaceC4052G, zBooleanValue2, zBooleanValue3, iIntValue, interfaceC21233l2, interfaceC21233l3, interfaceC21233l4, (InterfaceC21222a) objMo31795A3, interfaceC25604n2, 819462192);
        }
        return Unit.f64582a;
    }
}
