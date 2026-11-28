package com.apple.android.music.model;

import com.apple.android.music.typeadapter.SocialProfileFollowStatusTypeAdapter;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileFollowResponse extends C8236c {

    @JsonAdapter(SocialProfileFollowStatusTypeAdapter.class)
    @Expose
    public SocialProfileStatus followState;

    /* JADX INFO: renamed from: id */
    @Expose
    public String f46783id;

    @Expose
    public String serviceErrorLabel;

    @Expose
    public String serviceErrorMessage;
}
