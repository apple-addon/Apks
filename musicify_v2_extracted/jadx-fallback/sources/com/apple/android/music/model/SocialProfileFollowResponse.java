package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileFollowResponse extends Z6.c {

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.SocialProfileFollowStatusTypeAdapter.class)
    @com.google.gson.annotations.Expose
    public com.apple.android.music.model.SocialProfileStatus followState;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @com.google.gson.annotations.Expose
    public java.lang.String f45539id;

    @com.google.gson.annotations.Expose
    public java.lang.String serviceErrorLabel;

    @com.google.gson.annotations.Expose
    public java.lang.String serviceErrorMessage;

    public SocialProfileFollowResponse() {
            r0 = this;
            r0.<init>()
            return
    }
}
