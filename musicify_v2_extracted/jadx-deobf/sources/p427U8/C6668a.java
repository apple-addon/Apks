package p427U8;

import android.widget.CompoundButton;

/* JADX INFO: renamed from: U8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6668a implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public final a f22504a;

    /* JADX INFO: renamed from: b */
    public final int f22505b;

    /* JADX INFO: renamed from: U8.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: i */
        void mo9029i(int i10, CompoundButton compoundButton, boolean z10);
    }

    public C6668a(a aVar, int i10) {
        this.f22504a = aVar;
        this.f22505b = i10;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f22504a.mo9029i(this.f22505b, compoundButton, z10);
    }
}
