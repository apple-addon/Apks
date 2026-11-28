package com.apple.android.music.library2;

import android.content.Context;
import android.view.View;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.google.android.material.search.SearchView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import p195J3.C2446B;
import p343Q7.C4746e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library2.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC12873w implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45526a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45527b;

    public /* synthetic */ ViewOnClickListenerC12873w(Object obj, int i10) {
        this.f45526a = i10;
        this.f45527b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f45527b;
        switch (this.f45526a) {
            case 0:
                int i10 = LibraryTabbedContentFragment.f45366W;
                C4746e c4746e = (C4746e) obj;
                InterfaceC21222a<Unit> interfaceC21222a = c4746e.f15901h;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                EnumC13331b.m16922u(view.getContext(), ClickEvent.ClickTargetType.banner, ClickEvent.ClickActionType.DISMISS, "Close", null, null, null, null, c4746e.f15895b);
                break;
            case 1:
                int i11 = GenericProfileFragment.f48895y;
                Context context = view.getContext();
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj;
                genericProfileFragment.getClass();
                ArrayList arrayList = new ArrayList();
                HashMap mapM3848b = C2446B.m3848b("id", "FavoriteArtists");
                mapM3848b.put("locationType", ClickEvent.ClickTargetType.bubbleTip);
                mapM3848b.put("name", "FavoriteArtists");
                arrayList.add(mapM3848b);
                EnumC13331b.m16925x(context, arrayList);
                genericProfileFragment.m17607s1();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                searchView.f56434k.setText("");
                searchView.m22457i();
                break;
        }
    }
}
