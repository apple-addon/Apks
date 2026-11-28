package com.apple.android.music.p586ui.modal;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C15390O0 {

    /* JADX INFO: renamed from: a */
    public final List<C15410Z> f52122a;

    /* JADX INFO: renamed from: b */
    public final C15477y0 f52123b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4280i f52124c;

    /* JADX INFO: renamed from: d */
    public final C15417b1 f52125d;

    /* JADX INFO: renamed from: e */
    public final boolean f52126e;

    public C15390O0(List<C15410Z> list, C15477y0 c15477y0, InterfaceC4280i modifier, C15417b1 c15417b1, boolean z10) {
        C19981l.m26525g(modifier, "modifier");
        this.f52122a = list;
        this.f52123b = c15477y0;
        this.f52124c = modifier;
        this.f52125d = c15417b1;
        this.f52126e = z10;
    }

    public /* synthetic */ C15390O0(List list, C15477y0 c15477y0, InterfaceC4280i interfaceC4280i, C15417b1 c15417b1, int i10) {
        this((List<C15410Z>) list, (i10 & 2) != 0 ? null : c15477y0, (i10 & 4) != 0 ? InterfaceC4280i.a.f14547a : interfaceC4280i, (i10 & 8) != 0 ? null : c15417b1, true);
    }
}
