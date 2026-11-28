package U8;

import android.widget.CompoundButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0232a f22218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22219b;

    /* JADX INFO: renamed from: U8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0232a {
        void i(int i10, CompoundButton compoundButton, boolean z10);
    }

    public a(InterfaceC0232a interfaceC0232a, int i10) {
        this.f22218a = interfaceC0232a;
        this.f22219b = i10;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f22218a.i(this.f22219b, compoundButton, z10);
    }
}
