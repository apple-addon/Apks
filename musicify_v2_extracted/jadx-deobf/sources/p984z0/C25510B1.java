package p984z0;

import ai.C8531h;
import java.util.ArrayList;
import java.util.Iterator;
import p819pi.InterfaceC21665a;
import p903uj.AbstractC23577g;

/* JADX INFO: renamed from: z0.B1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25510B1 implements Iterator<Object>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C25600l1 f87755a;

    /* JADX INFO: renamed from: b */
    public final int f87756b;

    /* JADX INFO: renamed from: c */
    public final C25566a0 f87757c;

    /* JADX INFO: renamed from: d */
    public final AbstractC23577g f87758d;

    /* JADX INFO: renamed from: e */
    public final int f87759e;

    /* JADX INFO: renamed from: f */
    public int f87760f;

    public C25510B1(C25600l1 c25600l1, int i10, C25566a0 c25566a0, AbstractC23577g abstractC23577g) {
        this.f87755a = c25600l1;
        this.f87756b = i10;
        this.f87757c = c25566a0;
        this.f87758d = abstractC23577g;
        this.f87759e = c25600l1.f87984h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        ArrayList<Object> arrayList = this.f87757c.f87905a;
        return arrayList != null && this.f87760f < arrayList.size();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        ArrayList<Object> arrayList = this.f87757c.f87905a;
        if (arrayList != null) {
            int i10 = this.f87760f;
            this.f87760f = i10 + 1;
            obj = arrayList.get(i10);
        } else {
            obj = null;
        }
        boolean z10 = obj instanceof C25565a;
        C25600l1 c25600l1 = this.f87755a;
        if (z10) {
            return new C25603m1(c25600l1, ((C25565a) obj).f87904a, this.f87759e);
        }
        if (!(obj instanceof C25566a0)) {
            C25628v.m31961b("Unexpected group information structure");
            throw new C8531h();
        }
        return new C25513C1(c25600l1, this.f87756b, (C25566a0) obj, new C25570b1(this.f87758d, this.f87760f - 1));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
