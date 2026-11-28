package p163hc;

import Dh.e;
import Z6.d;
import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.VideoPageResponse;
import com.apple.android.music.video.VideoDetailFragment;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import p338q8.D8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements e<VideoPageResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f59188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ VideoDetailFragment f59189b;

    public a(VideoDetailFragment videoDetailFragment, ArrayList arrayList) {
        this.f59189b = videoDetailFragment;
        this.f59188a = arrayList;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Dh.e
    public final void accept(VideoPageResponse videoPageResponse) throws Throwable {
        VideoPageResponse videoPageResponse2 = videoPageResponse;
        VideoDetailFragment videoDetailFragment = this.f59189b;
        if (videoDetailFragment.f51527a == null) {
            videoDetailFragment.f51527a = videoPageResponse2.getPageData().getId();
        }
        CollectionItemView collectionItemView = videoPageResponse2.getContentItems().get(videoDetailFragment.f51527a);
        videoDetailFragment.f51533g = collectionItemView;
        if (videoDetailFragment.f51529c == null) {
            videoDetailFragment.f51529c = collectionItemView.getTitle();
        }
        List<String> moreMusicVideosByArtist = videoPageResponse2.getPageData().getMoreMusicVideosByArtist();
        ArrayList arrayList = this.f59188a;
        if (moreMusicVideosByArtist != null) {
            PageModule pageModuleR1 = VideoDetailFragment.r1(videoDetailFragment, videoPageResponse2.getPageData().getMoreMusicVideosByArtist(), videoPageResponse2.getContentItems(), videoDetailFragment.getString(R.string.more_from_artist, videoDetailFragment.f51533g.getSubTitle()));
            pageModuleR1.setBackgroundColor(videoDetailFragment.getResources().getColor(R.color.secondary_background_color));
            arrayList.add(new D8(pageModuleR1));
        }
        if (videoPageResponse2.getPageData().getMoreMusicVideosInGenre() != null) {
            PageModule pageModuleR2 = VideoDetailFragment.r1(videoDetailFragment, videoPageResponse2.getPageData().getMoreMusicVideosInGenre(), videoPageResponse2.getContentItems(), videoDetailFragment.getString(R.string.listeners_also_bought));
            pageModuleR2.setBackgroundColor(videoDetailFragment.getResources().getColor(R.color.secondary_background_color));
            arrayList.add(new D8(pageModuleR2));
        }
        PageModule pageModule = videoDetailFragment.f51532f;
        pageModule.setChildren(arrayList);
        d dVar = new d(videoDetailFragment.f51531e.getContext(), new b(videoDetailFragment.f51533g, pageModule), new d(), null);
        c cVar = new c(videoDetailFragment.f51531e.getContext(), null);
        cVar.f59192T = new BitSet(2);
        dVar.z(cVar);
        videoDetailFragment.f51531e.setAdapter(dVar);
        videoDetailFragment.f51530d.b();
        videoDetailFragment.onPageContentReady(videoDetailFragment.f51528b);
    }
}
