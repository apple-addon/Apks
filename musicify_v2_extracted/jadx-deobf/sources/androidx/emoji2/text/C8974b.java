package androidx.emoji2.text;

import android.os.Build;
import java.util.ArrayList;
import p359R2.C4946f;
import p359R2.C4947g;
import p359R2.C4948h;
import p359R2.C4952l;

/* JADX INFO: renamed from: androidx.emoji2.text.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8974b extends C8975c.h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8975c.a f31274a;

    public C8974b(C8975c.a aVar) {
        this.f31274a = aVar;
    }

    @Override // androidx.emoji2.text.C8975c.h
    /* JADX INFO: renamed from: a */
    public final void mo12119a(Throwable th2) {
        this.f31274a.f31288a.m12126f(th2);
    }

    @Override // androidx.emoji2.text.C8975c.h
    /* JADX INFO: renamed from: b */
    public final void mo12120b(C4952l c4952l) {
        C8975c.a aVar = this.f31274a;
        aVar.f31287c = c4952l;
        C4952l c4952l2 = aVar.f31287c;
        C8975c c8975c = aVar.f31288a;
        aVar.f31286b = new C4948h(c4952l2, c8975c.f31283g, c8975c.f31285i, Build.VERSION.SDK_INT >= 34 ? C4946f.m7180a() : C4947g.m7181a());
        C8975c c8975c2 = aVar.f31288a;
        c8975c2.getClass();
        ArrayList arrayList = new ArrayList();
        c8975c2.f31277a.writeLock().lock();
        try {
            c8975c2.f31279c = 1;
            arrayList.addAll(c8975c2.f31278b);
            c8975c2.f31278b.clear();
            c8975c2.f31277a.writeLock().unlock();
            c8975c2.f31280d.post(new C8975c.f(arrayList, c8975c2.f31279c, null));
        } catch (Throwable th2) {
            c8975c2.f31277a.writeLock().unlock();
            throw th2;
        }
    }
}
