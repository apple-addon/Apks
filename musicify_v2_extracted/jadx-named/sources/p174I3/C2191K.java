package p174I3;

import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.C12782H;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2191K implements C0549w.a, C17681c.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f7057a;

    public /* synthetic */ C2191K(Object obj) {
        this.f7057a = obj;
    }

    @Override // com.google.android.material.tabs.C17681c.b
    /* JADX INFO: renamed from: b */
    public void mo221b(TabLayout.C17675g c17675g, int i10) {
        List<? extends LibrarySections> list;
        LibrarySections librarySections;
        int i11 = LibraryTabbedContentFragment.f45366W;
        LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) this.f7057a;
        C12782H c12782h = libraryTabbedContentFragment.f45380g;
        String string = libraryTabbedContentFragment.getString((c12782h == null || (list = c12782h.f45285l) == null || (librarySections = (LibrarySections) C10083v.m14449e0(i10, list)) == null) ? R.string.empty : librarySections.getTitleResourceId());
        C19981l.m26524f(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        C19981l.m26524f(upperCase, "toUpperCase(...)");
        c17675g.m22525b(upperCase);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onTracksChanged(((C2243s0) this.f7057a).f7220i.f22337d);
    }
}
