package J3;

import C3.C1004w;
import F.C1094b;
import J4.A1;
import J4.C1377b2;
import J4.C1452q2;
import J4.G2;
import J4.i4;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.settings.services.MediaTransferService;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import p509z3.C7054q;

/* JADX INFO: renamed from: J3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1332d implements C1004w.b, i4.f, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7963b;

    public /* synthetic */ C1332d(Object obj, Object obj2) {
        this.f7962a = obj;
        this.f7963b = obj2;
    }

    @Override // C3.C1004w.b
    public void a(Object obj, C7054q c7054q) {
        ((InterfaceC1328b) obj).e((androidx.media3.exoplayer.c) this.f7963b, new InterfaceC1328b.C0071b(c7054q, ((K) this.f7962a).f7875e));
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
        com.apple.android.music.download.g gVar = MediaTransferService.f49219e;
        if (lVar != null && lVar.getItemCount() > 0) {
            int itemCount = lVar.getItemCount();
            HashMap map = new HashMap(itemCount);
            for (int i10 = 0; i10 < itemCount; i10++) {
                B6.f fVarA = lVar.a(i10);
                if (fVarA != null) {
                    B6.i iVar = (B6.i) fVarA;
                    map.put(Long.valueOf(iVar.f904a), iVar.f905b);
                    Objects.toString(iVar.f906c);
                }
            }
            lVar.getItemCount();
            map.size();
            for (Map.Entry entry : map.entrySet()) {
                if (((C1094b) this.f7962a).contains(entry.getKey())) {
                    return ((MediaLibrary) this.f7963b).u(new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_PID, ((Long) entry.getKey()).longValue()), MediaLibrary.d.SourceNone);
                }
            }
            lVar.release();
        }
        return p522zh.m.g(new SVMediaError(SVMediaError.a.NoError));
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        return ((C1377b2) g10).H(eVar, (String) this.f7962a, (A1.a) this.f7963b);
    }
}
