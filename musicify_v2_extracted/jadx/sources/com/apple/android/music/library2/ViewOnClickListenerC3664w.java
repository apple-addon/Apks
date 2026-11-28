package com.apple.android.music.library2;

import android.content.Context;
import android.view.View;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.google.android.material.search.SearchView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3664w implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44298b;

    public /* synthetic */ ViewOnClickListenerC3664w(Object obj, int i10) {
        this.f44297a = i10;
        this.f44298b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f44298b;
        switch (this.f44297a) {
            case 0:
                int i10 = LibraryTabbedContentFragment.f44138W;
                Q7.e eVar = (Q7.e) obj;
                p308oi.a<Unit> aVar = eVar.f15705h;
                if (aVar != null) {
                    aVar.invoke();
                }
                com.apple.android.music.metrics.b.u(view.getContext(), ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, "Close", null, null, null, null, eVar.f15699b);
                break;
            case 1:
                int i11 = GenericProfileFragment.f47608y;
                Context context = view.getContext();
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj;
                genericProfileFragment.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap mapB = J3.B.b("id", "FavoriteArtists");
                mapB.put("locationType", ClickEvent.ClickTargetType.bubbleTip);
                mapB.put("name", "FavoriteArtists");
                arrayList.add(mapB);
                com.apple.android.music.metrics.b.x(context, arrayList);
                genericProfileFragment.s1();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                searchView.f54972k.setText("");
                searchView.i();
                break;
        }
    }
}
