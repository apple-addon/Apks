package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.m7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16814m7 implements InterfaceC16859r7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16778i7 f54649a;

    /* JADX INFO: renamed from: b */
    public final C16501B1 f54650b;

    /* JADX INFO: renamed from: c */
    public final boolean f54651c;

    public C16814m7(C16501B1 c16501b1, InterfaceC16778i7 interfaceC16778i7) {
        C16929z6 c16929z6 = C16498A6.f54303a;
        this.f54650b = c16501b1;
        this.f54651c = interfaceC16778i7 instanceof AbstractC16562I6;
        this.f54649a = interfaceC16778i7;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: a */
    public final AbstractC16578K6 mo20603a() {
        InterfaceC16778i7 interfaceC16778i7 = this.f54649a;
        return interfaceC16778i7 instanceof AbstractC16578K6 ? (AbstractC16578K6) ((AbstractC16578K6) interfaceC16778i7).mo20368l(4, null) : interfaceC16778i7.mo20418b().m20397f();
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: b */
    public final boolean mo20604b(AbstractC16578K6 abstractC16578K6, AbstractC16578K6 abstractC16578K7) {
        if (!abstractC16578K6.zzc.equals(abstractC16578K7.zzc)) {
            return false;
        }
        if (this.f54651c) {
            return ((AbstractC16562I6) abstractC16578K6).zzb.equals(((AbstractC16562I6) abstractC16578K7).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: c */
    public final void mo20605c(Object obj, Object obj2) {
        C16868s7.m20661b(obj, obj2);
        if (this.f54651c) {
            C16929z6 c16929z6 = C16498A6.f54303a;
            if (((AbstractC16562I6) obj2).zzb.f54314a.isEmpty()) {
                return;
            }
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: d */
    public final int mo20606d(AbstractC16578K6 abstractC16578K6) {
        C16725d c16725d = abstractC16578K6.zzc;
        int i10 = c16725d.f54537c;
        if (i10 == -1) {
            c16725d.f54537c = 0;
            i10 = 0;
        }
        if (this.f54651c) {
            C16877t7 c16877t7 = ((AbstractC16562I6) abstractC16578K6).zzb.f54314a;
            if (c16877t7.f54810b > 0) {
                C16514C6.m20374e(c16877t7.m20721b(0));
                throw null;
            }
            Iterator it = c16877t7.m20722c().iterator();
            if (it.hasNext()) {
                C16514C6.m20374e((Map.Entry) it.next());
                throw null;
            }
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: e */
    public final int mo20607e(AbstractC16578K6 abstractC16578K6) {
        abstractC16578K6.zzc.getClass();
        if (this.f54651c) {
            return ((AbstractC16562I6) abstractC16578K6).zzb.f54314a.hashCode() + 26870523;
        }
        return 506991;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: f */
    public final void mo20608f(Object obj, C16903w6 c16903w6) throws IOException {
        Iterator itM20376b = ((AbstractC16562I6) obj).zzb.m20376b();
        if (itM20376b.hasNext()) {
            ((InterfaceC16506B6) ((Map.Entry) itM20376b.next()).getKey()).mo20371c();
            throw null;
        }
        ((AbstractC16578K6) obj).zzc.getClass();
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: g */
    public final boolean mo20609g(Object obj) {
        ((AbstractC16562I6) obj).zzb.m20377c();
        return true;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16859r7
    /* JADX INFO: renamed from: h */
    public final void mo20610h(Object obj) {
        this.f54650b.getClass();
        C16725d c16725d = ((AbstractC16578K6) obj).zzc;
        if (c16725d.f54538d) {
            c16725d.f54538d = false;
        }
        C16929z6 c16929z6 = C16498A6.f54303a;
        ((AbstractC16562I6) obj).zzb.m20375a();
    }
}
