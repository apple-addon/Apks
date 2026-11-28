package com.apple.android.music.common.fragment;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import com.apple.android.music.common.C12177y;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p672hb.C18908l;
import p693ib.C19136d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11886d implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42735a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42736b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42737c;

    public /* synthetic */ C11886d(MusicContentFragment musicContentFragment, LinkedHashMap linkedHashMap) {
        this.f42736b = musicContentFragment;
        this.f42737c = linkedHashMap;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        String strM16208o;
        Object obj3 = this.f42737c;
        Object obj4 = this.f42736b;
        switch (this.f42735a) {
            case 0:
                MenuItem menuItem = (MenuItem) obj;
                C12177y navTab = (C12177y) obj2;
                C19981l.m26525g(menuItem, "menuItem");
                C19981l.m26525g(navTab, "navTab");
                EnumC12179z enumC12179z = navTab.f43902a;
                if (enumC12179z != null && (strM16208o = enumC12179z.m16208o()) != null) {
                    ((LinkedHashMap) obj3).put(strM16208o, navTab);
                }
                ((MusicContentFragment) obj4).f42639f.add(enumC12179z != null ? enumC12179z.m16209p() : null);
                menuItem.setIntent(new Intent(enumC12179z != null ? enumC12179z.name() : null));
                Integer numValueOf = enumC12179z != null ? Integer.valueOf(enumC12179z.m16206g()) : null;
                if (numValueOf != null) {
                    menuItem.setIcon(numValueOf.intValue());
                } else {
                    menuItem.setIcon((Drawable) null);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                C18908l.m25129a((C19136d) obj4, (InterfaceC21222a) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C11886d(C19136d c19136d, InterfaceC21222a interfaceC21222a, int i10) {
        this.f42736b = c19136d;
        this.f42737c = interfaceC21222a;
    }
}
