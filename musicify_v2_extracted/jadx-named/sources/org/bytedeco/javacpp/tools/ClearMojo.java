package org.bytedeco.javacpp.tools;

import java.io.IOException;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.bytedeco.javacpp.Loader;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Mojo(defaultPhase = LifecyclePhase.NONE, name = "clear", requiresProject = false)
public class ClearMojo extends AbstractMojo {
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.apache.maven.plugin.MojoExecutionException */
    public void execute() throws MojoExecutionException {
        try {
            Loader.clearCacheDir();
        } catch (IOException e10) {
            throw new MojoExecutionException(e10.toString());
        }
    }
}
