package com.apple.android.music.common;

import ad.C8488h;
import android.graphics.Bitmap;
import bd.InterfaceC9949h;
import com.apple.android.music.common.views.InterfaceC12132f0;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import java.util.ArrayList;
import java.util.Iterator;
import p108F.C1199a;
import p183Ic.InterfaceC2368m;
import p225Kc.InterfaceC3281v;
import p369Rc.AbstractC5091f;
import p369Rc.C5090e;

/* JADX INFO: renamed from: com.apple.android.music.common.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11504H implements InterfaceC9949h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8488h f41644a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String[] f41645b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CustomImageView f41646c;

    public C11504H(CustomImageView customImageView, C8488h c8488h, String[] strArr) {
        this.f41646c = customImageView;
        this.f41644a = c8488h;
        this.f41645b = strArr;
    }

    @Override // bd.InterfaceC9949h
    /* JADX INFO: renamed from: c */
    public final void mo11004c(int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC2368m interfaceC2368m : (C1199a.e) this.f41644a.f29418y.values()) {
            if (interfaceC2368m instanceof AbstractC5091f) {
                arrayList.add((AbstractC5091f) interfaceC2368m);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        CustomImageView customImageView = this.f41646c;
        if (!zIsEmpty) {
            customImageView.setExtraImageLoadCallback(new a(arrayList, i10, i11));
        }
        customImageView.getFourUpLayer().mo16151b(customImageView, i10, i11, this.f41645b);
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC12132f0.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f41647a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f41648b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f41649c;

        public a(ArrayList arrayList, int i10, int i11) {
            this.f41647a = arrayList;
            this.f41648b = i10;
            this.f41649c = i11;
        }

        @Override // com.apple.android.music.common.views.InterfaceC12132f0.a
        /* JADX INFO: renamed from: c */
        public final void mo15763c() {
            C11504H.this.f41646c.setExtraImageLoadCallback(null);
        }

        @Override // com.apple.android.music.common.views.InterfaceC12132f0.a
        /* JADX INFO: renamed from: d */
        public final void mo15764d(Bitmap bitmap) {
            C11504H c11504h = C11504H.this;
            c11504h.f41646c.setExtraImageLoadCallback(null);
            InterfaceC3281v<Bitmap> interfaceC3281vM7378d = C5090e.m7378d(ComponentCallbacks2C16267c.m20091a(c11504h.f41646c.getContext()).f53758a, bitmap);
            Iterator it = this.f41647a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                CustomImageView customImageView = c11504h.f41646c;
                if (!zHasNext) {
                    customImageView.setImageBitmap(interfaceC3281vM7378d.get());
                    return;
                }
                interfaceC3281vM7378d = ((AbstractC5091f) it.next()).mo3730a(customImageView.getContext(), interfaceC3281vM7378d, this.f41648b, this.f41649c);
            }
        }

        @Override // com.apple.android.music.common.views.InterfaceC12132f0.a
        public final void invalidate(int i10, int i11, int i12, int i13) {
        }
    }
}
