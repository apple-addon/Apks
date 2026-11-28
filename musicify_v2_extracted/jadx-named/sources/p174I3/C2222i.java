package p174I3;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.InterfaceC9234j;
import java.util.ArrayList;
import p003A3.InterfaceC0057l;
import p112F3.C1255m;
import p216K3.C3157E;
import p216K3.C3162J;
import p216K3.C3165M;
import p216K3.C3169Q;
import p216K3.C3176a;
import p277N3.C3815b;
import p277N3.C3819f;
import p297O3.C4326i;
import p318P3.C4578b;
import p401T3.C6281e;
import p481X3.C7642i;
import p501Y3.C7906b;

/* JADX INFO: renamed from: I3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2222i implements InterfaceC2255y0 {

    /* JADX INFO: renamed from: a */
    public final Context f7155a;

    /* JADX INFO: renamed from: b */
    public final C4326i f7156b;

    public C2222i(Context context) {
        this.f7155a = context;
        this.f7156b = new C4326i(context);
    }

    @Override // p174I3.InterfaceC2255y0
    /* JADX INFO: renamed from: a */
    public final InterfaceC9234j[] mo3598a(Handler handler, C9200c.b bVar, C9200c.b bVar2, C9200c.b bVar3, C9200c.b bVar4) {
        ArrayList arrayList = new ArrayList();
        Context context = this.f7155a;
        C7642i.c cVar = new C7642i.c(context);
        C4326i c4326i = this.f7156b;
        cVar.f26004c = c4326i;
        cVar.f26005d = 5000L;
        cVar.f26006e = handler;
        cVar.f26007f = bVar;
        cVar.f26008g = 50;
        C1255m.m2211y(!cVar.f26003b);
        Handler handler2 = cVar.f26006e;
        C1255m.m2211y((handler2 == null && cVar.f26007f == null) || !(handler2 == null || cVar.f26007f == null));
        cVar.f26003b = true;
        arrayList.add(new C7642i(cVar));
        C3165M.c cVar2 = new C3165M.c(context);
        C1255m.m2211y(!cVar2.f10365d);
        cVar2.f10365d = true;
        if (cVar2.f10364c == null) {
            cVar2.f10364c = new C3165M.e(new InterfaceC0057l[0]);
        }
        if (cVar2.f10367f == null) {
            if (cVar2.f10368g == null) {
                cVar2.f10368g = new C3162J(context);
            }
            if (cVar2.f10366e == null) {
                cVar2.f10366e = C3165M.b.f10361a;
            }
            C3157E.a aVar = new C3157E.a(context);
            C3176a c3176a = context != null ? null : cVar2.f10363b;
            Context context2 = aVar.f10263a;
            if (context2 == null) {
                aVar.f10266d = c3176a;
            }
            C3162J c3162j = cVar2.f10368g;
            aVar.f10264b = c3162j;
            aVar.f10265c = cVar2.f10366e;
            if (c3162j == null) {
                aVar.f10264b = new C3162J(context2);
            }
            cVar2.f10367f = new C3157E(aVar);
        } else {
            C1255m.m2211y(cVar2.f10368g == null);
            C1255m.m2211y(cVar2.f10366e == null);
        }
        arrayList.add(new C3169Q(this.f7155a, c4326i, handler, bVar2, new C3165M(cVar2)));
        arrayList.add(new C6281e(bVar3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList.add(new C4578b(bVar4, looper));
        }
        arrayList.add(new C7906b());
        arrayList.add(new C3819f(new C3815b.a(context)));
        return (InterfaceC9234j[]) arrayList.toArray(new InterfaceC9234j[0]);
    }

    @Override // p174I3.InterfaceC2255y0
    /* JADX INFO: renamed from: b */
    public final void mo3599b(InterfaceC9234j interfaceC9234j) {
        interfaceC9234j.getClass();
    }
}
