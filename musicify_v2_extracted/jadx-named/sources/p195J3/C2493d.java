package p195J3;

import androidx.media3.exoplayer.C9200c;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.settings.services.MediaTransferService;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import p028B6.C0249f;
import p028B6.C0252i;
import p047C3.C0549w;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p108F.C1201b;
import p196J4.AbstractServiceC2541A1;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2677b2;
import p196J4.C2767q2;
import p259M6.C3651d;
import p987z3.C25738q;

/* JADX INFO: renamed from: J3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2493d implements C0549w.b, BinderC2721i4.f, InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8053a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8054b;

    public /* synthetic */ C2493d(Object obj, Object obj2) {
        this.f8053a = obj;
        this.f8054b = obj2;
    }

    @Override // p047C3.C0549w.b
    /* JADX INFO: renamed from: a */
    public void mo830a(Object obj, C25738q c25738q) {
        ((InterfaceC2489b) obj).mo3939e((C9200c) this.f8054b, new InterfaceC2489b.b(c25738q, ((C2464K) this.f8053a).f7964e));
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        EnumC12368g enumC12368g = MediaTransferService.f50587e;
        if (abstractC10525l != null && abstractC10525l.getItemCount() > 0) {
            int itemCount = abstractC10525l.getItemCount();
            HashMap map = new HashMap(itemCount);
            for (int i10 = 0; i10 < itemCount; i10++) {
                C0249f c0249fMo15149a = abstractC10525l.mo15149a(i10);
                if (c0249fMo15149a != null) {
                    C0252i c0252i = (C0252i) c0249fMo15149a;
                    map.put(Long.valueOf(c0252i.f885a), c0252i.f886b);
                    Objects.toString(c0252i.f887c);
                }
            }
            abstractC10525l.getItemCount();
            map.size();
            for (Map.Entry entry : map.entrySet()) {
                if (((C1201b) this.f8053a).contains(entry.getKey())) {
                    return ((MediaLibrary) this.f8054b).mo15097u(new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_PID, ((Long) entry.getKey()).longValue()), MediaLibrary.EnumC10499d.SourceNone);
                }
            }
            abstractC10525l.release();
        }
        return AbstractC25927m.m32287g(new SVMediaError(SVMediaError.EnumC10513a.NoError));
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        return ((C2677b2) c2572g2).m4318H(eVar, (String) this.f8053a, (AbstractServiceC2541A1.a) this.f8054b);
    }
}
