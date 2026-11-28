package com.apple.android.music.library3;

import ai.C8531h;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.InterfaceC12784J;
import com.apple.android.music.mli.C13354c;
import com.apple.android.music.mli.C13362k;
import com.apple.android.music.mli.MLIFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p262M9.C3671p;
import p356R.C4907d;
import p419U0.C6544d;
import p662h0.C18856m;
import p740l0.C20027P0;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;

/* JADX INFO: renamed from: com.apple.android.music.library3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12977e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45818a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45819b;

    public /* synthetic */ C12977e(Object obj, int i10) {
        this.f45818a = i10;
        this.f45819b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f45819b;
        switch (this.f45818a) {
            case 0:
                C25549S DisposableEffect = (C25549S) obj;
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                Bundle arguments = libraryComposeContentFragment.getArguments();
                if (arguments != null) {
                    InterfaceC12784J.f45292t.getClass();
                    String str = InterfaceC12784J.a.f45294b;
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
                            C3671p.m5699p(C0953M.m1666g(libraryComposeContentFragment), R.id.action_library_download, bundle, null, null, 12);
                        }
                    }
                }
                return new LibraryComposeContentFragment.C12916g();
            case 1:
                String js = (String) obj;
                C19981l.m26525g(js, "js");
                C13362k c13362k = ((MLIFragment) obj2).f46673b;
                if (c13362k != null) {
                    c13362k.evaluateJavascript(js, new C13354c());
                }
                return Unit.f64582a;
            case 2:
                return Unit.f64582a;
            default:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) obj;
                C20027P0 c20027p0 = (C20027P0) obj2;
                C6544d c6544d = (C6544d) c20027p0.f64701W.f66412y.getValue();
                if (c6544d == null) {
                    c6544d = C6544d.f22020e;
                }
                InterfaceC20458A interfaceC20458AM26619e = c20027p0.f64699U.m26619e();
                if (interfaceC20458AM26619e != null) {
                    return C18856m.m25095b(c6544d, interfaceC20458AM26619e, interfaceC20458A);
                }
                C4907d.m7142d("Required value was null.");
                throw new C8531h();
        }
    }
}
