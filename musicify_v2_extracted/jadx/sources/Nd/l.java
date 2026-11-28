package Nd;

import Hd.r;
import J4.C1431m1;
import J4.E0;
import J4.H;
import J4.H0;
import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Id.e f13409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Od.d f13410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f13411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f13412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Pd.b f13413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.a f13414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Qd.a f13415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Od.c f13416i;

    @Inject
    public l(Context context, Id.e eVar, Od.d dVar, q qVar, Executor executor, Pd.b bVar, Qd.a aVar, Qd.a aVar2, Od.c cVar) {
        this.f13408a = context;
        this.f13409b = eVar;
        this.f13410c = dVar;
        this.f13411d = qVar;
        this.f13412e = executor;
        this.f13413f = bVar;
        this.f13414g = aVar;
        this.f13415h = aVar2;
        this.f13416i = cVar;
    }

    public final void a(final Hd.l lVar, int i10) {
        Id.b bVarB;
        Id.m mVarV = this.f13409b.v(lVar.f6273a);
        new Id.b(Id.g.a.OK, 0L);
        final long j10 = 0;
        while (true) {
            Pd.b.a aVar = new Pd.b.a() { // from class: Nd.h
                @Override // Pd.b.a
                public final Object d() {
                    return Boolean.valueOf(this.f13397a.f13410c.U(lVar));
                }
            };
            Pd.b bVar = this.f13413f;
            if (!((Boolean) bVar.b(aVar)).booleanValue()) {
                final l lVar2 = this;
                final Hd.l lVar3 = lVar;
                bVar.b(new Pd.b.a() { // from class: Nd.k
                    @Override // Pd.b.a
                    public final Object d() {
                        l lVar4 = this.f13405a;
                        lVar4.f13410c.H(lVar4.f13414g.b() + j10, lVar3);
                        return null;
                    }
                });
                return;
            }
            final Iterable iterable = (Iterable) bVar.b(new E0(this, lVar));
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (mVarV == null) {
                Ld.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", lVar);
                bVarB = new Id.b(Id.g.a.FATAL_ERROR, -1L);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Od.f) it.next()).a());
                }
                if (lVar.c() != null) {
                    Od.c cVar = this.f13416i;
                    Objects.requireNonNull(cVar);
                    Kd.a aVar2 = (Kd.a) bVar.b(new C1431m1(cVar, 1));
                    Hd.j.a aVar3 = new Hd.j.a();
                    aVar3.f6263f = new HashMap();
                    aVar3.f6261d = Long.valueOf(this.f13414g.b());
                    aVar3.f6262e = Long.valueOf(this.f13415h.b());
                    aVar3.f6258a = "GDT_CLIENT_METRICS";
                    Ed.c cVar2 = new Ed.c("proto");
                    aVar2.getClass();
                    Lg.h hVar = r.f6289a;
                    hVar.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        hVar.a(aVar2, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    aVar3.f6260c = new Hd.o(cVar2, byteArrayOutputStream.toByteArray());
                    arrayList.add(mVarV.a(aVar3.b()));
                }
                bVarB = mVarV.b(new Id.a(arrayList, lVar.f6274b));
            }
            Id.g.a aVar4 = Id.g.a.TRANSIENT_ERROR;
            Id.g.a aVar5 = bVarB.f7597a;
            if (aVar5 == aVar4) {
                final l lVar4 = this;
                final Hd.l lVar5 = lVar;
                bVar.b(new Pd.b.a() { // from class: Nd.i
                    @Override // Pd.b.a
                    public final Object d() {
                        l lVar6 = this.f13399a;
                        Od.d dVar = lVar6.f13410c;
                        dVar.Y(iterable);
                        dVar.H(lVar6.f13414g.b() + j10, lVar5);
                        return null;
                    }
                });
                lVar4.f13411d.a(lVar5, i10 + 1, true);
                return;
            }
            l lVar6 = this;
            Hd.l lVar7 = lVar;
            bVar.b(new j(lVar6, iterable));
            if (aVar5 == Id.g.a.OK) {
                long jMax = Math.max(j10, bVarB.f7598b);
                if (lVar7.c() != null) {
                    bVar.b(new H0(lVar6));
                }
                j10 = jMax;
            } else if (aVar5 == Id.g.a.INVALID_PAYLOAD) {
                HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strK = ((Od.f) it2.next()).a().k();
                    if (map.containsKey(strK)) {
                        map.put(strK, Integer.valueOf(((Integer) map.get(strK)).intValue() + 1));
                    } else {
                        map.put(strK, 1);
                    }
                }
                bVar.b(new H(lVar6, map));
            }
            this = lVar6;
            lVar = lVar7;
        }
    }
}
