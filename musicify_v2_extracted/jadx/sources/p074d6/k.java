package p074d6;

import X5.c;
import android.content.Context;
import java.util.ArrayList;
import p020ai.r;
import p129fi.a;
import p178i6.g;
import p178i6.h;
import p178i6.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f56656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f56657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f56659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p198j6.g f56660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f56661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f56662g;

    public k(g gVar, ArrayList arrayList, int i10, g gVar2, p198j6.g gVar3, c cVar, boolean z10) {
        this.f56656a = gVar;
        this.f56657b = arrayList;
        this.f56658c = i10;
        this.f56659d = gVar2;
        this.f56660e = gVar3;
        this.f56661f = cVar;
        this.f56662g = z10;
    }

    public final void a(g gVar, i iVar) {
        Context context = gVar.f59590a;
        g gVar2 = this.f56656a;
        if (context != gVar2.f59590a) {
            throw new IllegalStateException(("Interceptor '" + iVar + "' cannot modify the request's context.").toString());
        }
        if (gVar.f59591b == i.f59635a) {
            throw new IllegalStateException(("Interceptor '" + iVar + "' cannot set the request's data to null.").toString());
        }
        if (gVar.f59592c != gVar2.f59592c) {
            throw new IllegalStateException(("Interceptor '" + iVar + "' cannot modify the request's target.").toString());
        }
        if (gVar.f59610v != gVar2.f59610v) {
            throw new IllegalStateException(("Interceptor '" + iVar + "' cannot modify the request's lifecycle.").toString());
        }
        if (gVar.w == gVar2.w) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + iVar + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(g gVar, p150gi.c cVar) {
        j jVar;
        i iVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f56655e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f56655e = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objA = jVar.f56653c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = jVar.f56655e;
        if (i11 == 0) {
            r.b(objA);
            ArrayList arrayList = this.f56657b;
            int i12 = this.f56658c;
            if (i12 > 0) {
                a(gVar, (i) arrayList.get(i12 - 1));
            }
            iVar = (i) arrayList.get(i12);
            k kVar = new k(this.f56656a, arrayList, i12 + 1, gVar, this.f56660e, this.f56661f, this.f56662g);
            jVar.f56651a = this;
            jVar.f56652b = iVar;
            jVar.f56655e = 1;
            objA = iVar.a(kVar, jVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i iVar2 = jVar.f56652b;
            k kVar2 = jVar.f56651a;
            r.b(objA);
            iVar = iVar2;
            this = kVar2;
        }
        h hVar = (h) objA;
        this.a(hVar.b(), iVar);
        return hVar;
    }

    @Override // d6.i.a
    public final g getRequest() {
        return this.f56659d;
    }
}
