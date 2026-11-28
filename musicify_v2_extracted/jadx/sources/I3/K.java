package I3;

import C3.C1004w;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements C1004w.a, com.google.android.material.tabs.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6989a;

    public /* synthetic */ K(Object obj) {
        this.f6989a = obj;
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(TabLayout.g gVar, int i10) {
        List<? extends LibrarySections> list;
        LibrarySections librarySections;
        int i11 = LibraryTabbedContentFragment.f44138W;
        LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) this.f6989a;
        com.apple.android.music.library2.H h3 = libraryTabbedContentFragment.f44152g;
        String string = libraryTabbedContentFragment.getString((h3 == null || (list = h3.l) == null || (librarySections = (LibrarySections) p042bi.v.e0(i10, list)) == null) ? R.string.empty : librarySections.getTitleResourceId());
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
        gVar.b(upperCase);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onTracksChanged(((s0) this.f6989a).f7148i.f22054d);
    }
}
