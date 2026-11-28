package p480X2;

import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import p048C4.C0558f;
import p803oi.InterfaceC21222a;
import p822q0.C21806i1;

/* JADX INFO: renamed from: X2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7606i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25860a;

    public /* synthetic */ C7606i(int i10) {
        this.f25860a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f25860a) {
            case 0:
                throw new IllegalStateException("No default size");
            case 1:
                float f10 = SocialEditProfileOptionsFragment.f51412g;
                return C0558f.m1093h(Boolean.FALSE);
            default:
                return C21806i1.f70899a;
        }
    }
}
