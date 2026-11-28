package com.apple.android.music.search.fragments.viewpager;

import android.content.Context;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import bi.C10075n;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.QueryContextLink;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.search.SearchViewModel;
import kotlin.jvm.internal.C19981l;
import p886u.C23380a;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14726i extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Search2ResultsPagerFragment f50377a;

    public C14726i(Search2ResultsPagerFragment search2ResultsPagerFragment) {
        this.f50377a = search2ResultsPagerFragment;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        QueryContextLink[] queryContextLinkArr;
        C19981l.m26525g(widget, "widget");
        int i10 = Search2ResultsPagerFragment.f50285u0;
        Search2ResultsPagerFragment search2ResultsPagerFragment = this.f50377a;
        SearchViewModel<Object> searchViewModel = search2ResultsPagerFragment.f2846c0;
        if (searchViewModel == null || (queryContextLinkArr = searchViewModel.links) == null || search2ResultsPagerFragment.isFragmentFinishing() || search2ResultsPagerFragment.getContext() == null) {
            return;
        }
        Context contextRequireContext = search2ResultsPagerFragment.requireContext();
        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.link;
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        QueryContextLink queryContextLink = (QueryContextLink) C10075n.m14359S(queryContextLinkArr);
        EnumC13331b.m16922u(contextRequireContext, clickTargetType, clickActionType, "Source", queryContextLink != null ? queryContextLink.getUrl() : null, null, null, null, "searchQueryContext");
        C23380a c23380aM29684a = new C23380a.d().m29684a();
        Context contextRequireContext2 = search2ResultsPagerFragment.requireContext();
        QueryContextLink queryContextLink2 = (QueryContextLink) C10075n.m14359S(queryContextLinkArr);
        c23380aM29684a.m29680a(contextRequireContext2, Uri.parse(queryContextLink2 != null ? queryContextLink2.getUrl() : null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        C19981l.m26525g(ds, "ds");
        super.updateDrawState(ds);
        ds.setUnderlineText(false);
    }
}
