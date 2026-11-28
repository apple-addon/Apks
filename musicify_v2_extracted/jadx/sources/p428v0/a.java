package p428v0;

import java.util.LinkedHashMap;
import p104ee.h;
import p291o1.C5583s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements e {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public d f77097a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public f f77098b0;

    @Override // O0.i.c
    public final void k2() {
        d dVar = this.f77097a0;
        if (dVar != null) {
            n1();
            h hVar = dVar.f77107d;
            f fVar = (f) ((LinkedHashMap) hVar.f57256a).get(this);
            if (fVar != null) {
                fVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) hVar.f57256a;
                f fVar2 = (f) linkedHashMap.get(this);
                if (fVar2 != null) {
                }
                linkedHashMap.remove(this);
                dVar.f77106c.add(fVar);
            }
        }
    }

    @Override // p428v0.e
    public final void n1() {
        this.f77098b0 = null;
        C5583s.a(this);
    }
}
