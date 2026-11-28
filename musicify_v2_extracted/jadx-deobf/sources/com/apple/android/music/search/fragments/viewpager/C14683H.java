package com.apple.android.music.search.fragments.viewpager;

import ai.C8541r;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.search.C14657a;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p196J4.C2663Z;
import p292Nj.InterfaceC4052G;
import p712ja.C19390M0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment$setupViewPager$1", m24904f = "SearchViewPagerFragment.kt", m24905l = {107}, m24906m = "invokeSuspend")
public final class C14683H extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public SearchViewPagerFragment f50246a;

    /* JADX INFO: renamed from: b */
    public SearchViewPagerFragment f50247b;

    /* JADX INFO: renamed from: c */
    public int f50248c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ SearchViewPagerFragment f50249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14683H(SearchViewPagerFragment searchViewPagerFragment, Continuation<? super C14683H> continuation) {
        super(2, continuation);
        this.f50249d = searchViewPagerFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C14683H(this.f50249d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C14683H) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        SearchViewPagerFragment searchViewPagerFragment;
        SearchViewPagerFragment searchViewPagerFragment2;
        int iIntValue;
        ViewPager2 viewPager2;
        C14657a c14657a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f50248c;
        SearchViewPagerFragment searchViewPagerFragment3 = this.f50249d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                try {
                    C19390M0 c19390m0 = C19390M0.f62101a;
                    this.f50246a = searchViewPagerFragment3;
                    this.f50247b = searchViewPagerFragment3;
                    this.f50248c = 1;
                    c19390m0.getClass();
                    obj = C19390M0.m25705c().m25680e(C19390M0.f62105e, new Integer(0), this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                    searchViewPagerFragment2 = searchViewPagerFragment3;
                } catch (Exception unused) {
                    searchViewPagerFragment = searchViewPagerFragment3;
                    int i11 = SearchViewPagerFragment.f50344k0;
                    searchViewPagerFragment2 = searchViewPagerFragment;
                    iIntValue = 0;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                searchViewPagerFragment2 = this.f50247b;
                searchViewPagerFragment = this.f50246a;
                try {
                    C8541r.m11034b(obj);
                } catch (Exception unused2) {
                    int i12 = SearchViewPagerFragment.f50344k0;
                    searchViewPagerFragment2 = searchViewPagerFragment;
                    iIntValue = 0;
                }
            }
            iIntValue = ((Number) obj).intValue();
            searchViewPagerFragment2.f50348i0 = iIntValue;
            if (!searchViewPagerFragment3.canLoadContent()) {
                searchViewPagerFragment3.f50348i0 = 1;
            }
            Bundle arguments = searchViewPagerFragment3.getArguments();
            searchViewPagerFragment3.f50346g0 = new C14657a(searchViewPagerFragment3, searchViewPagerFragment3.isAddMusicToPlaylistMode(), searchViewPagerFragment3.f2844a0, searchViewPagerFragment3.f2845b0, arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0);
            ViewPager2 viewPager3 = searchViewPagerFragment3.f50345f0;
            RecyclerView.AbstractC9405f adapter = viewPager3 != null ? viewPager3.getAdapter() : null;
            C14657a c14657a2 = searchViewPagerFragment3.f50346g0;
            Objects.toString(viewPager3);
            Objects.toString(adapter);
            Objects.toString(c14657a2);
            ViewPager2 viewPager4 = searchViewPagerFragment3.f50345f0;
            if ((viewPager4 != null ? viewPager4.getAdapter() : null) == null && (c14657a = searchViewPagerFragment3.f50346g0) != null) {
                ViewPager2 viewPager5 = searchViewPagerFragment3.f50345f0;
                if (viewPager5 != null) {
                    viewPager5.setAdapter(c14657a);
                }
                ViewPager2 viewPager6 = searchViewPagerFragment3.f50345f0;
                if (viewPager6 != null) {
                    viewPager6.m13906d(searchViewPagerFragment3.f50348i0, false);
                }
                ViewPager2 viewPager7 = searchViewPagerFragment3.f50345f0;
                if (viewPager7 != null) {
                    viewPager7.setOrientation(0);
                }
            }
            TabLayout tabLayout = searchViewPagerFragment3.f50347h0;
            if (tabLayout != null && (viewPager2 = searchViewPagerFragment3.f50345f0) != null) {
                searchViewPagerFragment3.f50349j0 = new C17681c(tabLayout, viewPager2, true, new C2663Z(searchViewPagerFragment3, 7));
            }
            C17681c c17681c = searchViewPagerFragment3.f50349j0;
            if (c17681c != null) {
                c17681c.m22534a();
            }
            ViewPager2 viewPager8 = searchViewPagerFragment3.f50345f0;
            if (viewPager8 != null) {
                viewPager8.setUserInputEnabled(false);
            }
            ViewPager2 viewPager9 = searchViewPagerFragment3.f50345f0;
            if (viewPager9 != null) {
                viewPager9.setOffscreenPageLimit(1);
            }
            return Unit.f64582a;
        } catch (CancellationException e10) {
            throw e10;
        }
    }
}
