package p433v5;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f77310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f77312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f77314e;

    public i(h hVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f77314e = hVar;
        this.f77310a = obj;
        this.f77311b = arrayList;
        this.f77312c = obj2;
        this.f77313d = arrayList2;
    }

    @Override // v5.p.d
    public final void e(p pVar) {
        pVar.y(this);
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p pVar) {
        h hVar = this.f77314e;
        Object obj = this.f77310a;
        if (obj != null) {
            hVar.s(obj, this.f77311b, null);
        }
        Object obj2 = this.f77312c;
        if (obj2 != null) {
            hVar.s(obj2, this.f77313d, null);
        }
    }
}
