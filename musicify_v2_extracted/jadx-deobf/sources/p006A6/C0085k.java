package p006A6;

import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C12566l;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.apple.android.music.profiles.ArtistEpoxyController;
import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.util.FlacStreamMetadata;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.search.SearchView;
import p047C3.C0549w;
import p083Dh.InterfaceC0871c;
import p083Dh.InterfaceC0873e;
import p196J4.C2745m4;
import p196J4.C2754o1;
import p855rf.C22957A;
import p943x2.C24877V;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: A6.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0085k implements InterfaceC0871c, C0549w.a, InterfaceC0873e, InterfaceC10427i0, BinarySearchSeeker.SeekTimestampConverter, C22957A.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f307a;

    public /* synthetic */ C0085k(Object obj) {
        this.f307a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        ((LibraryCollectionPlaybackQueueItemProvider) this.f307a).fillCloudAlbumIds((AbstractC10525l) obj);
    }

    @Override // p083Dh.InterfaceC0871c
    public Object apply(Object obj, Object obj2) {
        SVMediaError sVMediaError = (SVMediaError) obj2;
        ((C10503a) this.f307a).f38384t.mo1744c((AbstractC10525l) obj);
        return sVMediaError;
    }

    @Override // p855rf.C22957A.b
    /* JADX INFO: renamed from: b */
    public C24877V mo224b(View view, C24877V c24877v, C22957A.c cVar) {
        MaterialToolbar materialToolbar = ((SearchView) this.f307a).f56429g;
        boolean zM29278d = C22957A.m29278d(materialToolbar);
        materialToolbar.setPadding(c24877v.m30980b() + (zM29278d ? cVar.f76675c : cVar.f76673a), cVar.f76674b, c24877v.m30981c() + (zM29278d ? cVar.f76673a : cVar.f76675c), cVar.f76676d);
        return c24877v;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        ArtistEpoxyController.addAboutSection$lambda$22$lambda$19((ArtistEpoxyController) this.f307a, (C12566l) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        C2745m4 c2745m4 = ((C2754o1.c) this.f307a).f8969a;
        ((InterfaceC25705F.c) obj).onTimelineChanged(c2745m4.f8908j, c2745m4.f8909k);
    }

    @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
    public long timeUsToTargetTime(long j10) {
        return ((FlacStreamMetadata) this.f307a).getSampleNumber(j10);
    }
}
