package com.apple.android.music.player;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.player.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3939j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f46969d;

    public /* synthetic */ C3939j(Object obj, Object obj2, Object obj3, int i10) {
        this.f46966a = i10;
        this.f46967b = obj;
        this.f46968c = obj2;
        this.f46969d = obj3;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f46966a) {
            case 0:
                for (ViewDataBinding viewDataBinding : (List) this.f46967b) {
                    float translationY = viewDataBinding.f30564d.getTranslationY();
                    A a10 = (A) this.f46968c;
                    if (translationY != a10.f45819J) {
                        View view = viewDataBinding.f30564d;
                        N7.b bVarF0 = A.f0(view.getTranslationY(), a10.f45819J, view);
                        if (bVarF0 != null) {
                            ((ArrayList) this.f46969d).add(bVarF0);
                        }
                    }
                }
                break;
            default:
                ((p308oi.p) ((InterfaceC7000t0) this.f46969d).getValue()).invoke((D7.n) this.f46967b, this.f46968c);
                break;
        }
        return Unit.f62964a;
    }
}
