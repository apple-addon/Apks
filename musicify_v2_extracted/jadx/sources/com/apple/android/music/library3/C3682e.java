package com.apple.android.music.library3;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mli.MLIFragment;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3682e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44589b;

    public /* synthetic */ C3682e(Object obj, int i10) {
        this.f44588a = i10;
        this.f44589b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f44589b;
        switch (this.f44588a) {
            case 0:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                Bundle arguments = libraryComposeContentFragment.getArguments();
                if (arguments != null) {
                    com.apple.android.music.library2.J.f44065t.getClass();
                    String str = com.apple.android.music.library2.J.a.f44067b;
                    if (arguments.getBoolean(str)) {
                        Bundle arguments2 = libraryComposeContentFragment.getArguments();
                        if (arguments2 != null) {
                            arguments2.remove(str);
                        }
                        if (libraryComposeContentFragment.isDownloadedMusicMode() && !(libraryComposeContentFragment instanceof LibraryDownloadsComposeContentFragment)) {
                            libraryComposeContentFragment.isDownloadedMusicMode();
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("intent_key_library_downloaded_music", true);
                            Context contextRequireContext = libraryComposeContentFragment.requireContext();
                            LibrarySections librarySections = LibrarySections.DOWNLOADED;
                            bundle.putString("intent_key_library_detail_title", contextRequireContext.getString(librarySections.getTitleResourceId()));
                            bundle.putInt("intent_key_library_detail_pagetype_position", librarySections.getPosition());
                            M9.p.p(E1.M.g(libraryComposeContentFragment), R.id.action_library_download, bundle, null, null, 12);
                        }
                    }
                }
                return new LibraryComposeContentFragment.C3671g();
            case 1:
                String js = (String) obj;
                kotlin.jvm.internal.l.g(js, "js");
                com.apple.android.music.mli.k kVar = ((MLIFragment) obj2).f45430b;
                if (kVar != null) {
                    kVar.evaluateJavascript(js, new com.apple.android.music.mli.c());
                }
                return Unit.f62964a;
            case 2:
                return Unit.f62964a;
            default:
                p252m1.A a10 = (p252m1.A) obj;
                p233l0.P0 p8 = (p233l0.P0) obj2;
                U0.d dVar = (U0.d) p8.f63080W.f64762y.getValue();
                if (dVar == null) {
                    dVar = U0.d.f21744e;
                }
                p252m1.A aE = p8.f63078U.e();
                if (aE != null) {
                    return p153h0.m.b(dVar, aE, a10);
                }
                R.d.d("Required value was null.");
                throw new p020ai.h();
        }
    }
}
