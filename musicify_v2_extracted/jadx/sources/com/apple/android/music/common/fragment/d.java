package com.apple.android.music.common.fragment;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import com.apple.android.music.common.C3569y;
import com.apple.android.music.common.EnumC3570z;
import java.util.LinkedHashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41542a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41544c;

    public /* synthetic */ d(MusicContentFragment musicContentFragment, LinkedHashMap linkedHashMap) {
        this.f41543b = musicContentFragment;
        this.f41544c = linkedHashMap;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        String strO;
        Object obj3 = this.f41544c;
        Object obj4 = this.f41543b;
        switch (this.f41542a) {
            case 0:
                MenuItem menuItem = (MenuItem) obj;
                C3569y navTab = (C3569y) obj2;
                kotlin.jvm.internal.l.g(menuItem, "menuItem");
                kotlin.jvm.internal.l.g(navTab, "navTab");
                EnumC3570z enumC3570z = navTab.f42696a;
                if (enumC3570z != null && (strO = enumC3570z.o()) != null) {
                    ((LinkedHashMap) obj3).put(strO, navTab);
                }
                ((MusicContentFragment) obj4).f41447f.add(enumC3570z != null ? enumC3570z.p() : null);
                menuItem.setIntent(new Intent(enumC3570z != null ? enumC3570z.name() : null));
                Integer numValueOf = enumC3570z != null ? Integer.valueOf(enumC3570z.g()) : null;
                if (numValueOf != null) {
                    menuItem.setIcon(numValueOf.intValue());
                } else {
                    menuItem.setIcon((Drawable) null);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                p162hb.l.a((p183ib.d) obj4, (p308oi.a) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ d(p183ib.d dVar, p308oi.a aVar, int i10) {
        this.f41543b = dVar;
        this.f41544c = aVar;
    }
}
