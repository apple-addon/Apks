package p831qc;

import android.content.Intent;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p480X2.InterfaceC7616s;
import p542a3.C8401n;
import p651g3.C18637B;
import p651g3.InterfaceC18651k;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: qc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22786j implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f75908a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f75909b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f75910c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Intent f75911d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f75912e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20618O.c f75913f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f75914g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f75915h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f75916j;

    public C22786j(String str, String str2, boolean z10, Intent intent, boolean z11, C20618O.c cVar, boolean z12, boolean z13, boolean z14) {
        this.f75908a = str;
        this.f75909b = str2;
        this.f75910c = z10;
        this.f75911d = intent;
        this.f75912e = z11;
        this.f75913f = cVar;
        this.f75914g = z12;
        this.f75915h = z13;
        this.f75916j = z14;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        C22794r.m29116a(this.f75908a, this.f75909b, false, this.f75910c, Column.mo24783a(C18637B.m24770c(aVar)), C8401n.m10906a(this.f75911d), interfaceC25604n2, C13449BR.showDescription);
        InterfaceC7616s interfaceC7616sM24770c = C18637B.m24770c(aVar);
        C22794r.m29118c(this.f75912e, this.f75913f, this.f75914g, this.f75915h, this.f75916j, interfaceC7616sM24770c, interfaceC25604n2, 0);
        return Unit.f64582a;
    }
}
