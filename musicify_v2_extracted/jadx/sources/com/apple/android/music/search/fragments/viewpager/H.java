package com.apple.android.music.search.fragments.viewpager;

import J4.Z;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment$setupViewPager$1", f = "SearchViewPagerFragment.kt", l = {107}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SearchViewPagerFragment f48881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SearchViewPagerFragment f48882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SearchViewPagerFragment f48884d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(SearchViewPagerFragment searchViewPagerFragment, Continuation<? super H> continuation) {
        super(2, continuation);
        this.f48884d = searchViewPagerFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H(this.f48884d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((H) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        SearchViewPagerFragment searchViewPagerFragment;
        SearchViewPagerFragment searchViewPagerFragment2;
        int iIntValue;
        ViewPager2 viewPager2;
        com.apple.android.music.search.a aVar;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f48883c;
        SearchViewPagerFragment searchViewPagerFragment3 = this.f48884d;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                try {
                    M0 m10 = M0.f60526a;
                    this.f48881a = searchViewPagerFragment3;
                    this.f48882b = searchViewPagerFragment3;
                    this.f48883c = 1;
                    m10.getClass();
                    obj = M0.c().e(M0.f60530e, new Integer(0), this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                    searchViewPagerFragment2 = searchViewPagerFragment3;
                } catch (Exception unused) {
                    searchViewPagerFragment = searchViewPagerFragment3;
                    int i11 = SearchViewPagerFragment.f48977k0;
                    searchViewPagerFragment2 = searchViewPagerFragment;
                    iIntValue = 0;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                searchViewPagerFragment2 = this.f48882b;
                searchViewPagerFragment = this.f48881a;
                try {
                    p020ai.r.b(obj);
                } catch (Exception unused2) {
                    int i12 = SearchViewPagerFragment.f48977k0;
                    searchViewPagerFragment2 = searchViewPagerFragment;
                    iIntValue = 0;
                }
            }
            iIntValue = ((Number) obj).intValue();
            searchViewPagerFragment2.f48981i0 = iIntValue;
            if (!searchViewPagerFragment3.canLoadContent()) {
                searchViewPagerFragment3.f48981i0 = 1;
            }
            Bundle arguments = searchViewPagerFragment3.getArguments();
            searchViewPagerFragment3.f48979g0 = new com.apple.android.music.search.a(searchViewPagerFragment3, searchViewPagerFragment3.isAddMusicToPlaylistMode(), searchViewPagerFragment3.f2842a0, searchViewPagerFragment3.f2843b0, arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0);
            ViewPager2 viewPager3 = searchViewPagerFragment3.f48978f0;
            RecyclerView.f adapter = viewPager3 != null ? viewPager3.getAdapter() : null;
            com.apple.android.music.search.a aVar3 = searchViewPagerFragment3.f48979g0;
            Objects.toString(viewPager3);
            Objects.toString(adapter);
            Objects.toString(aVar3);
            ViewPager2 viewPager4 = searchViewPagerFragment3.f48978f0;
            if ((viewPager4 != null ? viewPager4.getAdapter() : null) == null && (aVar = searchViewPagerFragment3.f48979g0) != null) {
                ViewPager2 viewPager5 = searchViewPagerFragment3.f48978f0;
                if (viewPager5 != null) {
                    viewPager5.setAdapter(aVar);
                }
                ViewPager2 viewPager6 = searchViewPagerFragment3.f48978f0;
                if (viewPager6 != null) {
                    viewPager6.d(searchViewPagerFragment3.f48981i0, false);
                }
                ViewPager2 viewPager7 = searchViewPagerFragment3.f48978f0;
                if (viewPager7 != null) {
                    viewPager7.setOrientation(0);
                }
            }
            TabLayout tabLayout = searchViewPagerFragment3.f48980h0;
            if (tabLayout != null && (viewPager2 = searchViewPagerFragment3.f48978f0) != null) {
                searchViewPagerFragment3.f48982j0 = new com.google.android.material.tabs.c(tabLayout, viewPager2, true, new Z(searchViewPagerFragment3, 7));
            }
            com.google.android.material.tabs.c cVar = searchViewPagerFragment3.f48982j0;
            if (cVar != null) {
                cVar.a();
            }
            ViewPager2 viewPager8 = searchViewPagerFragment3.f48978f0;
            if (viewPager8 != null) {
                viewPager8.setUserInputEnabled(false);
            }
            ViewPager2 viewPager9 = searchViewPagerFragment3.f48978f0;
            if (viewPager9 != null) {
                viewPager9.setOffscreenPageLimit(1);
            }
            return Unit.f62964a;
        } catch (CancellationException e10) {
            throw e10;
        }
    }
}
