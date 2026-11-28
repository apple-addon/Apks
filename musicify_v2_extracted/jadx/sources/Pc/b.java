package Pc;

import Ic.h;
import Ic.i;
import Oc.j;
import Oc.q;
import Oc.r;
import Oc.s;
import Oc.v;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements r<j, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h<Integer> f15371b = h.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q<j, j> f15372a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements s<j, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<j, j> f15373a = new q<>();

        @Override // Oc.s
        public final r<j, InputStream> c(v vVar) {
            return new b(this.f15373a);
        }
    }

    public b(q<j, j> qVar) {
        this.f15372a = qVar;
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(j jVar) {
        return true;
    }

    @Override // Oc.r
    public final r.a<InputStream> b(j jVar, int i10, int i11, i iVar) {
        j jVar2 = jVar;
        q<j, j> qVar = this.f15372a;
        if (qVar != null) {
            q.a aVarA = q.a.a(0, 0, jVar2);
            Object objA = qVar.f14968a.a(aVarA);
            ArrayDeque arrayDeque = q.a.f14969d;
            synchronized (arrayDeque) {
                arrayDeque.offer(aVarA);
            }
            j jVar3 = (j) objA;
            if (jVar3 == null) {
                qVar.f14968a.d(q.a.a(0, 0, jVar2), jVar2);
            } else {
                jVar2 = jVar3;
            }
        }
        return new r.a<>(jVar2, new com.bumptech.glide.load.data.j(jVar2, ((Integer) iVar.c(f15371b)).intValue()));
    }
}
