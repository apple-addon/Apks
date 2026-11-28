package ge;

import de.C18127h;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p129G.C1477b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: ge.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18745o implements InterfaceC18748r {

    /* JADX INFO: renamed from: a */
    public final Object f60350a;

    /* JADX INFO: renamed from: b */
    public final Object f60351b;

    public C18745o(C18747q c18747q, InterfaceC18748r interfaceC18748r) {
        this.f60350a = interfaceC18748r;
        Objects.requireNonNull(c18747q);
        this.f60351b = c18747q;
    }

    @Override // ge.InterfaceC18748r
    /* JADX INFO: renamed from: a */
    public void mo7070a(String str, long j10, int i10, C1477b c1477b, long j11, long j12) {
        InterfaceC18748r interfaceC18748r = (InterfaceC18748r) this.f60350a;
        if (interfaceC18748r != null) {
            if (i10 == 2001) {
                C18747q c18747q = (C18747q) this.f60351b;
                c18747q.f60383a.m24858c("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", Integer.valueOf(c18747q.f60357i));
                Iterator it = c18747q.f60356h.f58257a.f58348j.iterator();
                while (it.hasNext()) {
                    ((C18127h.a) it.next()).zzh();
                }
                i10 = 2001;
            }
            interfaceC18748r.mo7070a(str, j10, i10, c1477b, j11, j12);
        }
    }

    @Override // ge.InterfaceC18748r
    /* JADX INFO: renamed from: b */
    public void mo7071b(String str, long j10, long j11, long j12) {
        InterfaceC18748r interfaceC18748r = (InterfaceC18748r) this.f60350a;
        if (interfaceC18748r != null) {
            interfaceC18748r.mo7071b(str, j10, j11, j12);
        }
    }

    public C18745o(InterfaceC21233l interfaceC21233l) {
        this.f60350a = interfaceC21233l;
        this.f60351b = new ConcurrentHashMap();
    }
}
