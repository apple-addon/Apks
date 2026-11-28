package com.apple.android.music.search.fragments.viewpager;

import android.content.Context;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.QueryContextLink;
import com.apple.android.music.search.SearchViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Search2ResultsPagerFragment f49010a;

    public i(Search2ResultsPagerFragment search2ResultsPagerFragment) {
        this.f49010a = search2ResultsPagerFragment;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        QueryContextLink[] queryContextLinkArr;
        kotlin.jvm.internal.l.g(widget, "widget");
        int i10 = Search2ResultsPagerFragment.f48920u0;
        Search2ResultsPagerFragment search2ResultsPagerFragment = this.f49010a;
        SearchViewModel<Object> searchViewModel = search2ResultsPagerFragment.f2844c0;
        if (searchViewModel == null || (queryContextLinkArr = searchViewModel.links) == null || search2ResultsPagerFragment.isFragmentFinishing() || search2ResultsPagerFragment.getContext() == null) {
            return;
        }
        Context contextRequireContext = search2ResultsPagerFragment.requireContext();
        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.link;
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        QueryContextLink queryContextLink = (QueryContextLink) p042bi.n.S(queryContextLinkArr);
        com.apple.android.music.metrics.b.u(contextRequireContext, clickTargetType, clickActionType, "Source", queryContextLink != null ? queryContextLink.getUrl() : null, null, null, null, "searchQueryContext");
        p409u.a aVarA = new u.a.d().a();
        Context contextRequireContext2 = search2ResultsPagerFragment.requireContext();
        QueryContextLink queryContextLink2 = (QueryContextLink) p042bi.n.S(queryContextLinkArr);
        aVarA.a(contextRequireContext2, Uri.parse(queryContextLink2 != null ? queryContextLink2.getUrl() : null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        kotlin.jvm.internal.l.g(ds, "ds");
        super.updateDrawState(ds);
        ds.setUnderlineText(false);
    }
}
