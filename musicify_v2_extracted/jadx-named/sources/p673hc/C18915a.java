package p673hc;

import com.apple.android.music.R;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.VideoPageResponse;
import com.apple.android.music.video.VideoDetailFragment;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import p083Dh.InterfaceC0873e;
import p524Z6.C8237d;
import p829q8.C21929D8;

/* JADX INFO: renamed from: hc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18915a implements InterfaceC0873e<VideoPageResponse> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f60748a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VideoDetailFragment f60749b;

    public C18915a(VideoDetailFragment videoDetailFragment, ArrayList arrayList) {
        this.f60749b = videoDetailFragment;
        this.f60748a = arrayList;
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
    @Override // p083Dh.InterfaceC0873e
    public final void accept(VideoPageResponse videoPageResponse) throws Throwable {
        VideoPageResponse videoPageResponse2 = videoPageResponse;
        VideoDetailFragment videoDetailFragment = this.f60749b;
        if (videoDetailFragment.f52913a == null) {
            videoDetailFragment.f52913a = videoPageResponse2.getPageData().getId();
        }
        CollectionItemView collectionItemView = videoPageResponse2.getContentItems().get(videoDetailFragment.f52913a);
        videoDetailFragment.f52919g = collectionItemView;
        if (videoDetailFragment.f52915c == null) {
            videoDetailFragment.f52915c = collectionItemView.getTitle();
        }
        List<String> moreMusicVideosByArtist = videoPageResponse2.getPageData().getMoreMusicVideosByArtist();
        ArrayList arrayList = this.f60748a;
        if (moreMusicVideosByArtist != null) {
            PageModule pageModuleM19500r1 = VideoDetailFragment.m19500r1(videoDetailFragment, videoPageResponse2.getPageData().getMoreMusicVideosByArtist(), videoPageResponse2.getContentItems(), videoDetailFragment.getString(R.string.more_from_artist, videoDetailFragment.f52919g.getSubTitle()));
            pageModuleM19500r1.setBackgroundColor(videoDetailFragment.getResources().getColor(R.color.secondary_background_color));
            arrayList.add(new C21929D8(pageModuleM19500r1));
        }
        if (videoPageResponse2.getPageData().getMoreMusicVideosInGenre() != null) {
            PageModule pageModuleM19500r2 = VideoDetailFragment.m19500r1(videoDetailFragment, videoPageResponse2.getPageData().getMoreMusicVideosInGenre(), videoPageResponse2.getContentItems(), videoDetailFragment.getString(R.string.listeners_also_bought));
            pageModuleM19500r2.setBackgroundColor(videoDetailFragment.getResources().getColor(R.color.secondary_background_color));
            arrayList.add(new C21929D8(pageModuleM19500r2));
        }
        PageModule pageModule = videoDetailFragment.f52918f;
        pageModule.setChildren(arrayList);
        C8237d c8237d = new C8237d(videoDetailFragment.f52917e.getContext(), new C18916b(videoDetailFragment.f52919g, pageModule), new C18918d(), null);
        C18917c c18917c = new C18917c(videoDetailFragment.f52917e.getContext(), null);
        c18917c.f60752T = new BitSet(2);
        c8237d.m10771z(c18917c);
        videoDetailFragment.f52917e.setAdapter(c8237d);
        videoDetailFragment.f52916d.m16160b();
        videoDetailFragment.onPageContentReady(videoDetailFragment.f52914b);
    }
}
