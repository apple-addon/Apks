package p341qc;

import X2.s;
import android.content.Intent;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p005a3.n;
import p135g3.B;
import p135g3.k;
import p263mc.O;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f74200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f74202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f74203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f74204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O.c f74205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f74206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f74207h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f74208j;

    public j(String str, String str2, boolean z10, Intent intent, boolean z11, O.c cVar, boolean z12, boolean z13, boolean z14) {
        this.f74200a = str;
        this.f74201b = str2;
        this.f74202c = z10;
        this.f74203d = intent;
        this.f74204e = z11;
        this.f74205f = cVar;
        this.f74206g = z12;
        this.f74207h = z13;
        this.f74208j = z14;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        s.a aVar = s.a.f25535a;
        r.a(this.f74200a, this.f74201b, false, this.f74202c, Column.a(B.c(aVar)), n.a(this.f74203d), interfaceC6988n2, BR.showDescription);
        s sVarC = B.c(aVar);
        r.c(this.f74204e, this.f74205f, this.f74206g, this.f74207h, this.f74208j, sVarC, interfaceC6988n2, 0);
        return Unit.f62964a;
    }
}
