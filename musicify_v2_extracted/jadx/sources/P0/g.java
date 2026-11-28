package P0;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AutofillValue f15265a;

    public g(AutofillValue autofillValue) {
        this.f15265a = autofillValue;
    }

    @Override // P0.p
    public final CharSequence a() {
        AutofillValue autofillValue = this.f15265a;
        if (autofillValue.isText()) {
            return autofillValue.getTextValue();
        }
        return null;
    }

    @Override // P0.p
    public final Boolean b() {
        AutofillValue autofillValue = this.f15265a;
        if (autofillValue.isToggle()) {
            return Boolean.valueOf(autofillValue.getToggleValue());
        }
        return null;
    }
}
