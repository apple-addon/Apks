package p910v5;

import java.util.ArrayList;

/* JADX INFO: renamed from: v5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23652i extends C23662s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f79066a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f79067b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f79068c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f79069d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23651h f79070e;

    public C23652i(C23651h c23651h, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f79070e = c23651h;
        this.f79066a = obj;
        this.f79067b = arrayList;
        this.f79068c = obj2;
        this.f79069d = arrayList2;
    }

    @Override // p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: e */
    public final void mo17323e(AbstractC23659p abstractC23659p) {
        abstractC23659p.mo30032y(this);
    }

    @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: f */
    public final void mo17324f(AbstractC23659p abstractC23659p) {
        C23651h c23651h = this.f79070e;
        Object obj = this.f79066a;
        if (obj != null) {
            c23651h.m30002s(obj, this.f79067b, null);
        }
        Object obj2 = this.f79068c;
        if (obj2 != null) {
            c23651h.m30002s(obj2, this.f79069d, null);
        }
    }
}
