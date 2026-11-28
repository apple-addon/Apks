package p118F9;

import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.model.CollectionItemView;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p589ts.AdtsExtractor;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.util.Objects;
import kotlin.Pair;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p089E1.C0953M;
import p520Z2.C8052B0;
import p520Z2.C8114e1;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: F9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1357c implements InterfaceC0875g, InterfaceC21642d, InterfaceC0873e, ExtractorsFactory {
    /* JADX INFO: renamed from: a */
    public static String m2282a(int i10, String str) {
        return str + i10;
    }

    /* JADX INFO: renamed from: b */
    public static Pair m2283b(int i10, C8114e1 c8114e1) {
        return new Pair(c8114e1, new C8052B0(i10));
    }

    /* JADX INFO: renamed from: d */
    public static void m2284d(int i10, int i11, int i12, int i13, int i14) {
        C0953M.m1661b(i10);
        C0953M.m1661b(i11);
        C0953M.m1661b(i12);
        C0953M.m1661b(i13);
        C0953M.m1661b(i14);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Objects.toString((SVMediaError) obj);
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        CollectionItemView itemAtIndex = (abstractC10525l == null || abstractC10525l.getItemCount() <= 0) ? null : abstractC10525l.getItemAtIndex(0);
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        return new C10530b(itemAtIndex);
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return FirebaseSessionsRegistrar.getComponents$lambda$1(c21660v);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public Extractor[] mo32310createExtractors() {
        return AdtsExtractor.lambda$static$0();
    }
}
