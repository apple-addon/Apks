package com.apple.android.music.common;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9142L;
import java.util.Objects;
import p017Ah.C0135a;

/* JADX INFO: renamed from: com.apple.android.music.common.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11843f implements InterfaceC9130B {

    /* JADX INFO: renamed from: a */
    public final AbstractC9187u.b f42620a;

    /* JADX INFO: renamed from: b */
    public final C0135a f42621b;

    /* JADX INFO: renamed from: c */
    public boolean f42622c = false;

    /* JADX INFO: renamed from: d */
    public final Object f42623d;

    public C11843f(InterfaceC9131C interfaceC9131C, AbstractC9187u.b bVar, C0135a c0135a) {
        this.f42620a = bVar;
        this.f42621b = c0135a;
        this.f42623d = interfaceC9131C;
    }

    @InterfaceC9142L(AbstractC9187u.a.ON_START)
    private void onStartEvent() {
        this.f42622c = true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.C, java.lang.Object] */
    @InterfaceC9142L(AbstractC9187u.a.ON_ANY)
    public void onLifecycleEvent() {
        if (this.f42622c) {
            ?? r10 = this.f42623d;
            if (r10.getLifecycle().mo12770b().compareTo(this.f42620a) <= 0) {
                C0135a c0135a = this.f42621b;
                Objects.toString(c0135a);
                Objects.toString(r10);
                c0135a.m319g();
                c0135a.m317d();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.C, java.lang.Object] */
    @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
    public void removeSelf() {
        this.f42623d.getLifecycle().mo12772d(this);
    }
}
