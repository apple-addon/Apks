package androidx.emoji2.text;

import R2.f;
import R2.g;
import R2.h;
import R2.l;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends c.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.a f30817a;

    public b(c.a aVar) {
        this.f30817a = aVar;
    }

    @Override // androidx.emoji2.text.c.h
    public final void a(Throwable th2) {
        this.f30817a.f30831a.f(th2);
    }

    @Override // androidx.emoji2.text.c.h
    public final void b(l lVar) {
        c.a aVar = this.f30817a;
        aVar.f30830c = lVar;
        l lVar2 = aVar.f30830c;
        c cVar = aVar.f30831a;
        aVar.f30829b = new h(lVar2, cVar.f30826g, cVar.f30828i, Build.VERSION.SDK_INT >= 34 ? f.a() : g.a());
        c cVar2 = aVar.f30831a;
        cVar2.getClass();
        ArrayList arrayList = new ArrayList();
        cVar2.f30820a.writeLock().lock();
        try {
            cVar2.f30822c = 1;
            arrayList.addAll(cVar2.f30821b);
            cVar2.f30821b.clear();
            cVar2.f30820a.writeLock().unlock();
            cVar2.f30823d.post(new c.f(arrayList, cVar2.f30822c, null));
        } catch (Throwable th2) {
            cVar2.f30820a.writeLock().unlock();
            throw th2;
        }
    }
}
