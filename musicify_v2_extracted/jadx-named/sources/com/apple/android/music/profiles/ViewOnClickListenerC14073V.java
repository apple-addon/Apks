package com.apple.android.music.profiles;

import android.content.Context;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import kotlin.jvm.internal.C19981l;
import p730k7.C19687e;
import p730k7.EnumC19685c;

/* JADX INFO: renamed from: com.apple.android.music.profiles.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC14073V implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48964b;

    public /* synthetic */ ViewOnClickListenerC14073V(Object obj, int i10) {
        this.f48963a = i10;
        this.f48964b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Attributes attributes;
        Object obj = this.f48964b;
        switch (this.f48963a) {
            case 0:
                int i10 = GenericProfileFragment.f48895y;
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj;
                MediaEntity data = genericProfileFragment.getVm().getData();
                String classicalUrl = (data == null || (attributes = data.getAttributes()) == null) ? null : attributes.getClassicalUrl();
                if (classicalUrl != null) {
                    C19687e c19687e = genericProfileFragment.f48905k;
                    if (c19687e == null) {
                        C19981l.m26531m("classicalHelper");
                        throw null;
                    }
                    Context contextRequireContext = genericProfileFragment.requireContext();
                    C19981l.m26524f(contextRequireContext, "requireContext(...)");
                    c19687e.mo26272e(contextRequireContext, classicalUrl, EnumC19685c.BUTTON);
                    return;
                }
                return;
            default:
                AlbumPageController.m15292x111c94e9((AlbumPageController) obj, view);
                return;
        }
    }
}
