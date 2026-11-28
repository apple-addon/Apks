package com.apple.android.music.common.fragment;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import p047C3.C0517c0;
import p174I3.C2256z;
import p558b0.C9592D1;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11885c extends DialogFragment implements DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: a */
    public C2256z f42733a;

    /* JADX INFO: renamed from: b */
    public Date f42734b;

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        int i10;
        int i11;
        int i12;
        if (this.f42734b == null) {
            Calendar calendar = Calendar.getInstance();
            i10 = calendar.get(1);
            i11 = calendar.get(2);
            i12 = calendar.get(5);
        } else {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(this.f42734b);
            i10 = calendar2.get(1);
            i11 = calendar2.get(2);
            i12 = calendar2.get(5);
        }
        return new DatePickerDialog(getActivity(), this, i10, i11, i12);
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11 + 1);
        sb2.append("/");
        sb2.append(i12);
        try {
            Date date = new SimpleDateFormat("MM/dd/yyyy").parse(C0517c0.m955a(i10, "/", sb2));
            Objects.toString(date);
            C2256z c2256z = this.f42733a;
            c2256z.getClass();
            int i13 = ChildAccountCreationBirthdayFragment.f44536e;
            if (date != null) {
                ((C9592D1) c2256z.f7263a).invoke(date);
            }
        } catch (ParseException unused) {
        }
    }
}
