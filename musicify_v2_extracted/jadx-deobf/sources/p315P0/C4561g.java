package p315P0;

import android.view.autofill.AutofillValue;

/* JADX INFO: renamed from: P0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4561g implements InterfaceC4570p {

    /* JADX INFO: renamed from: a */
    public final AutofillValue f15454a;

    public C4561g(AutofillValue autofillValue) {
        this.f15454a = autofillValue;
    }

    @Override // p315P0.InterfaceC4570p
    /* JADX INFO: renamed from: a */
    public final CharSequence mo6862a() {
        AutofillValue autofillValue = this.f15454a;
        if (autofillValue.isText()) {
            return autofillValue.getTextValue();
        }
        return null;
    }

    @Override // p315P0.InterfaceC4570p
    /* JADX INFO: renamed from: b */
    public final Boolean mo6863b() {
        AutofillValue autofillValue = this.f15454a;
        if (autofillValue.isToggle()) {
            return Boolean.valueOf(autofillValue.getToggleValue());
        }
        return null;
    }
}
