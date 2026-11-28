package com.apple.android.music.profiles;

import android.content.Context;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47676b;

    public /* synthetic */ V(Object obj, int i10) {
        this.f47675a = i10;
        this.f47676b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Attributes attributes;
        Object obj = this.f47676b;
        switch (this.f47675a) {
            case 0:
                int i10 = GenericProfileFragment.f47608y;
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj;
                MediaEntity data = genericProfileFragment.getVm().getData();
                String classicalUrl = (data == null || (attributes = data.getAttributes()) == null) ? null : attributes.getClassicalUrl();
                if (classicalUrl != null) {
                    p220k7.e eVar = genericProfileFragment.f47618k;
                    if (eVar == null) {
                        kotlin.jvm.internal.l.m("classicalHelper");
                        throw null;
                    }
                    Context contextRequireContext = genericProfileFragment.requireContext();
                    kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                    eVar.e(contextRequireContext, classicalUrl, p220k7.c.BUTTON);
                    return;
                }
                return;
            default:
                AlbumPageController.buildHeaderModelInternal$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29((AlbumPageController) obj, view);
                return;
        }
    }
}
