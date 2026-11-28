package p446V8;

import ad.C8488h;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.C16277k;
import com.bumptech.glide.ComponentCallbacks2C16278l;

/* JADX INFO: renamed from: V8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7053c extends ComponentCallbacks2C16278l {
    @Override // com.bumptech.glide.ComponentCallbacks2C16278l
    /* JADX INFO: renamed from: c */
    public final C16277k mo9590c(Class cls) {
        return new C7052b(this.f53827a, this, cls, this.f53828b);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C16278l
    /* JADX INFO: renamed from: j */
    public final C16277k mo9591j() {
        return (C7052b) super.mo9591j();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C16278l
    /* JADX INFO: renamed from: l */
    public final C16277k mo9592l() {
        return (C7052b) mo9590c(Drawable.class);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C16278l
    /* JADX INFO: renamed from: m */
    public final C16277k mo9593m() {
        return (C7052b) super.mo9593m();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C16278l
    /* JADX INFO: renamed from: p */
    public final C16277k mo9594p(String str) {
        return (C7052b) super.mo9594p(str);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C16278l
    /* JADX INFO: renamed from: q */
    public final C16277k mo9595q() {
        return (C7052b) super.mo9595q();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C16278l
    /* JADX INFO: renamed from: r */
    public final C16277k mo9596r(Integer num) {
        return (C7052b) super.mo9596r(num);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C16278l
    /* JADX INFO: renamed from: s */
    public final C16277k mo9597s(String str) {
        return (C7052b) super.mo9597s(str);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C16278l
    /* JADX INFO: renamed from: v */
    public final void mo9598v(C8488h c8488h) {
        if (c8488h instanceof C7051a) {
            super.mo9598v(c8488h);
        } else {
            super.mo9598v(new C7051a().mo9562a(c8488h));
        }
    }
}
