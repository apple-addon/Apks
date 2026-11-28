package A6;

import C3.C1004w;
import J4.C1441o1;
import J4.m4;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.i0;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C3615l;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.apple.android.music.profiles.ArtistEpoxyController;
import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.util.FlacStreamMetadata;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.search.SearchView;
import p365rf.A;
import p468x2.V;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Dh.c, C1004w.a, Dh.e, i0, BinarySearchSeeker.SeekTimestampConverter, A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f344a;

    public /* synthetic */ k(Object obj) {
        this.f344a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        ((LibraryCollectionPlaybackQueueItemProvider) this.f344a).fillCloudAlbumIds((com.apple.android.medialibrary.results.l) obj);
    }

    @Override // Dh.c
    public Object apply(Object obj, Object obj2) {
        SVMediaError sVMediaError = (SVMediaError) obj2;
        ((com.apple.android.medialibrary.library.a) this.f344a).f37790t.c((com.apple.android.medialibrary.results.l) obj);
        return sVMediaError;
    }

    @Override // rf.A.b
    public V b(View view, V v9, A.c cVar) {
        MaterialToolbar materialToolbar = ((SearchView) this.f344a).f54967g;
        boolean zD = A.d(materialToolbar);
        materialToolbar.setPadding(v9.b() + (zD ? cVar.f74953c : cVar.f74951a), cVar.f74952b, v9.c() + (zD ? cVar.f74951a : cVar.f74953c), cVar.f74954d);
        return v9;
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        ArtistEpoxyController.addAboutSection$lambda$22$lambda$19((ArtistEpoxyController) this.f344a, (C3615l) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        m4 m4Var = ((C1441o1.c) this.f344a).f8863a;
        ((F.c) obj).onTimelineChanged(m4Var.f8806j, m4Var.f8807k);
    }

    @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
    public long timeUsToTargetTime(long j10) {
        return ((FlacStreamMetadata) this.f344a).getSampleNumber(j10);
    }
}
