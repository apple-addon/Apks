package com.apple.android.music.library3;

import android.content.Context;
import android.view.View;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.model.CollectionItemView;
import java.io.Serializable;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12944P implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45726a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f45727b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f45728c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f45729d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f45730e;

    public /* synthetic */ C12944P(LibraryState libraryState, LibrarySections librarySections, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0) {
        this.f45728c = libraryState;
        this.f45729d = librarySections;
        this.f45727b = interfaceC21222a;
        this.f45730e = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f45726a) {
            case 0:
                if (((LibraryState) this.f45728c) == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f45730e;
                    interfaceC25623t0.setValue(Boolean.valueOf(!((Boolean) interfaceC25623t0.getValue()).booleanValue()));
                    ((LibrarySections) this.f45729d).setEnabled(((Boolean) interfaceC25623t0.getValue()).booleanValue());
                } else {
                    this.f45727b.invoke();
                }
                break;
            default:
                this.f45727b.invoke();
                CollectionItemView collectionItemView = (CollectionItemView) this.f45728c;
                if (collectionItemView != null) {
                    new C11663e((Context) this.f45729d, collectionItemView).mo2734x((View) this.f45730e, collectionItemView);
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C12944P(InterfaceC21222a interfaceC21222a, CollectionItemView collectionItemView, Context context, View view) {
        this.f45727b = interfaceC21222a;
        this.f45728c = collectionItemView;
        this.f45729d = context;
        this.f45730e = view;
    }
}
