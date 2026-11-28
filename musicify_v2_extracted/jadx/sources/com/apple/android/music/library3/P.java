package com.apple.android.music.library3;

import android.content.Context;
import android.view.View;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.model.CollectionItemView;
import java.io.Serializable;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44496a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f44498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44500e;

    public /* synthetic */ P(LibraryState libraryState, LibrarySections librarySections, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f44498c = libraryState;
        this.f44499d = librarySections;
        this.f44497b = aVar;
        this.f44500e = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f44496a) {
            case 0:
                if (((LibraryState) this.f44498c) == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f44500e;
                    interfaceC7000t0.setValue(Boolean.valueOf(!((Boolean) interfaceC7000t0.getValue()).booleanValue()));
                    ((LibrarySections) this.f44499d).setEnabled(((Boolean) interfaceC7000t0.getValue()).booleanValue());
                } else {
                    this.f44497b.invoke();
                }
                break;
            default:
                this.f44497b.invoke();
                CollectionItemView collectionItemView = (CollectionItemView) this.f44498c;
                if (collectionItemView != null) {
                    new C3413e((Context) this.f44499d, collectionItemView).x((View) this.f44500e, collectionItemView);
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ P(p308oi.a aVar, CollectionItemView collectionItemView, Context context, View view) {
        this.f44497b = aVar;
        this.f44498c = collectionItemView;
        this.f44499d = context;
        this.f44500e = view;
    }
}
