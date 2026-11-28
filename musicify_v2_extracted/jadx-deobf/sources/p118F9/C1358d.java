package p118F9;

import bi.C10055G;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.settings.services.MediaTransferService;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p589ts.PsExtractor;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p413Tf.InterfaceC6463e;
import p520Z2.C8135l1;
import p520Z2.EnumC8058E0;
import p877t4.C23277l;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: F9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1358d implements InterfaceC0875g, C0549w.a, InterfaceC0873e, InterfaceC21642d, ExtractorsFactory, InterfaceC6463e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4133a;

    public /* synthetic */ C1358d(int i10) {
        this.f4133a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static Map m2285a(String str, String str2) {
        return C10055G.m14318o(new Pair(str, str2));
    }

    /* JADX INFO: renamed from: b */
    public static Pair m2286b(EnumC8058E0 enumC8058E0, EnumC8058E0 enumC8058E1, Integer num) {
        return new Pair(new C8135l1(enumC8058E0, enumC8058E1), num);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        EnumC12368g enumC12368g = MediaTransferService.f50587e;
        Objects.toString((SVMediaError) obj);
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        switch (this.f4133a) {
            case 0:
                AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
                CollectionItemView itemAtIndex = (abstractC10525l == null || abstractC10525l.getItemCount() <= 0) ? null : abstractC10525l.getItemAtIndex(0);
                if (abstractC10525l != null) {
                    abstractC10525l.release();
                }
                return Long.valueOf(itemAtIndex != null ? itemAtIndex.getPersistentId() : 0L);
            default:
                return (C23277l) obj;
        }
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return FirebaseSessionsRegistrar.getComponents$lambda$2(c21660v);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return PsExtractor.lambda$static$0();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C1358d(InterfaceC2489b.a aVar, boolean z10, int i10) {
        this.f4133a = 1;
    }
}
