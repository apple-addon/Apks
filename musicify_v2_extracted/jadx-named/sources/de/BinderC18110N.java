package de;

import ve.BinderC23744b;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: de.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC18110N extends AbstractBinderC18105I {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C18122c f58264f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC18110N(C18122c c18122c) {
        super("com.google.android.gms.cast.framework.media.IImagePicker");
        this.f58264f = c18122c;
    }

    @Override // de.InterfaceC18106J
    /* JADX INFO: renamed from: e */
    public final InterfaceC23743a mo24082e() {
        return new BinderC23744b(this.f58264f);
    }
}
